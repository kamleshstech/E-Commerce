package com.ecom.payment.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.payment.dto.PaymentRequest;
import com.ecom.payment.dto.PaymentResponse;
import com.ecom.payment.dto.PaymentStatusUpdateRequest;
import com.ecom.payment.service.PaymentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PaymentController {
	
	private final PaymentService paymentService;
	
	@PostMapping
	public ResponseEntity<PaymentResponse> createPayment(@RequestBody PaymentRequest paymentRequest){
		PaymentResponse payment = paymentService.createPayment(paymentRequest);
		
		return ResponseEntity
					.status(HttpStatus.CREATED)
					.body(payment);
	}
	@GetMapping("/order/{orderId}") 
	public ResponseEntity<PaymentResponse> getPaymentByOrderId(@PathVariable String orderId){
		PaymentResponse paymentResponse = paymentService.getPaymentByOrderId(orderId);
		
		return ResponseEntity
						.ok(paymentResponse);
	}
	@PutMapping("/order/{paymentId}") 
	public ResponseEntity<PaymentResponse> updatePaymentStatus(@PathVariable Long paymentId, @RequestBody @Valid PaymentStatusUpdateRequest request){
		PaymentResponse updatePaymentStatus = paymentService.updatePaymentStatus(paymentId, request);
		return ResponseEntity
					.ok(updatePaymentStatus);
		
	}
}
