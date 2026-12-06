package com.ecom.payment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.payment.service.impl.RazorpayWebhookService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class WebhookController {
	
	private final RazorpayWebhookService webhookService;
	
	@PostMapping("/webhook/razorpay")
	public ResponseEntity<Void> handleWebhook(@RequestHeader("X-Razorpay-signature") String signature, 
			@RequestBody String payload){
		
		webhookService.processWebhook(signature, payload);
		
		return ResponseEntity
						.ok()
						.build();
	}

}
