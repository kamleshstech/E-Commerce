package com.ecom.payment.service;

import java.math.BigDecimal;

import com.ecom.payment.dto.GatewayOrderResponse;

public interface PaymentGateway {
	
	GatewayOrderResponse createOrder(String orderId, BigDecimal amount);
}
