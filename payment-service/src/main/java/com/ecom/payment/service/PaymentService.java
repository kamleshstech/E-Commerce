package com.ecom.payment.service;

import com.ecom.payment.dto.PaymentRequest;
import com.ecom.payment.dto.PaymentResponse;
import com.ecom.payment.dto.PaymentStatusUpdateRequest;

public interface PaymentService {
	
	PaymentResponse createPayment(PaymentRequest payment);
	PaymentResponse getPaymentByOrderId(String orderId);
	PaymentResponse updatePaymentStatus(Long paymentId, PaymentStatusUpdateRequest request);
}
