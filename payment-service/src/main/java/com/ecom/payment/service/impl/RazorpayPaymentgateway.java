package com.ecom.payment.service.impl;

import java.math.BigDecimal;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.ecom.payment.dto.GatewayOrderResponse;
import com.ecom.payment.service.PaymentGateway;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RazorpayPaymentgateway implements PaymentGateway{
	
	private final RazorpayClient razorpayClient;

	@Override
	public GatewayOrderResponse createOrder(String orderId, BigDecimal amount) {
		try {
			JSONObject jsonObj = new JSONObject();
					   jsonObj.put("amount", amount.multiply(BigDecimal.valueOf(100)));
					   jsonObj.put("currency", "INR");
					   jsonObj.put("receipt", orderId);
			Order order = razorpayClient.orders.create(jsonObj);
				
				return new GatewayOrderResponse(
						order.get("id"),
						order.get("currency"),
						amount,
						order.get("status"), "RAZOR-PAY"
						); 	
		} catch (RazorpayException ex) {
				throw new IllegalStateException("RazorpayOrder create failed"); 		
		}
		
	}	
}
