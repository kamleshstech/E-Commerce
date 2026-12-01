package com.ecom.payment.dto;

import java.math.BigDecimal;

import com.ecom.payment.enums.PaymentMethod;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {
@NotNull
	private String orderId;
@Positive
	private BigDecimal amount;
@NotNull
	private PaymentMethod paymentMethod;
}
