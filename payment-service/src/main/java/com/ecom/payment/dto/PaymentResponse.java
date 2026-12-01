package com.ecom.payment.dto;

import java.math.BigDecimal;

import com.ecom.payment.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
	private Long paymentId;
	private String orderId;
	private BigDecimal amount;
	private PaymentStatus status;
	private String transactionId;
}
