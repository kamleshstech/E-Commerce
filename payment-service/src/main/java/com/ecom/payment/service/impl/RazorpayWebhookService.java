package com.ecom.payment.service.impl;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.ecom.payment.client.InventoryClient;
import com.ecom.payment.client.OrderClient;
import com.ecom.payment.entity.Payment;
import com.ecom.payment.enums.PaymentStatus;
import com.ecom.payment.repository.PaymentRepository;
import com.razorpay.Utils;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Service
@Setter
@Getter
@RequiredArgsConstructor
@Slf4j
public class RazorpayWebhookService {
	
	private final PaymentRepository paymentRepository;
	private final OrderClient orderClient;
	private final InventoryClient inventoryClient;
	
	@Value("{razorpay.webhook-secret}")
	private String webhookSecret;
	
	public void processWebhook(String signature, String payload) {
		verifySignature(signature,payload);
		JSONObject jsonObj = new JSONObject(payload);
		String eventType = jsonObj.getString("event");
		log.info("Received RazorpayWebhook event ", eventType);
		
		switch (eventType) {
		case "payment.captured" -> handlePaymentSuccess(jsonObj);
		case "payment.failed" -> handlePaymentFailure(jsonObj);
		default -> log.warn("unhandled razorpay event"); 
		}
	}
	private void verifySignature(String signature, String payload) {
		try {
			Utils.verifyWebhookSignature(payload, signature, webhookSecret);
		} catch (Exception e) {
			log.error("Invalid razorpay webhook signature");
		}
	}
	private void handlePaymentSuccess(JSONObject jsonObj) {
		JSONObject paymentEntity = extractJsonEntity(jsonObj);
		String razorpayOrderId = paymentEntity.getString("order_id");
		String razorpayPaymentId = paymentEntity.getString("id");
		
		Payment payment = paymentRepository.findByTransactionId(razorpayOrderId)
							.orElseThrow( 
									()-> new IllegalStateException("Payment Not found for razorpay orderId : "+razorpayOrderId)
									);
		
		payment.setPaymentStatus(PaymentStatus.SUCCESS);
		payment.setGatewayPaymentId(razorpayPaymentId);
		
		orderClient.confirmOrder(payment.getOrderId());
		inventoryClient.commitInventory(payment.getOrderId()); 
	}
	private void handlePaymentFailure(JSONObject jsonObject ) {
		JSONObject jsonEntity = extractJsonEntity(jsonObject);
		String razorpayOrderId = jsonObject.getString("order_id");
		String razorpayPaymentId = jsonObject.getString("id");
		
		Payment payment = paymentRepository.findByTransactionId(razorpayOrderId)
							.orElseThrow(()-> new IllegalStateException("Payment Not found for razorpay orderId : "+razorpayOrderId));
		
		payment.setPaymentStatus(PaymentStatus.FAILED);
		payment.setGatewayPaymentId(razorpayPaymentId);
		
		orderClient.failOrder(payment.getOrderId());
		inventoryClient.rollbackInventory(payment.getOrderId());
	}
	private JSONObject extractJsonEntity(JSONObject jsonObj) {
		return jsonObj
					.getJSONObject("payload")
					.getJSONObject("payment")
					.getJSONObject("entity");
	}
}
