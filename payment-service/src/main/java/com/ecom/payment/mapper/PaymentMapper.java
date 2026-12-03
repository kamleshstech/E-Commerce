package com.ecom.payment.mapper;

import com.ecom.payment.dto.PaymentRequest;
import com.ecom.payment.dto.PaymentResponse;
import com.ecom.payment.entity.Payment;
import com.ecom.payment.enums.PaymentStatus;
import com.ecom.payment.util.TransactionGenrator;

public class PaymentMapper {
		
	public Payment toEntity(PaymentRequest paymentRequest){
		return Payment
					.builder()
					.orderId(paymentRequest.getOrderId())
					.amount(paymentRequest.getAmount())
					.paymentStatus(PaymentStatus.PENDING)
					.paymentMethod(paymentRequest.getPaymentMethod())
					.transactionId(TransactionGenrator.generate())
					.build();
	}
	public PaymentResponse toResponse(Payment payment) {
		return PaymentResponse
					.builder()
					.paymentId(payment.getId())
					.orderId(payment.getOrderId())
					.amount(payment.getAmount())
					.status(payment.getPaymentStatus())
					.transactionId(payment.getTransactionId())
					.build();
	}
}
