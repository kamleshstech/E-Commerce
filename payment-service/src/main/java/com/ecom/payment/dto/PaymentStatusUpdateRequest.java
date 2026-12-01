package com.ecom.payment.dto;

import com.ecom.payment.enums.PaymentStatus;

import jakarta.validation.constraints.NotNull;

public class PaymentStatusUpdateRequest {
@NotNull	
	PaymentStatus paymentStatus;
}
