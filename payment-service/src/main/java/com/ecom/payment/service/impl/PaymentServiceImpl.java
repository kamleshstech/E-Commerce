package com.ecom.payment.service.impl;

import org.springframework.stereotype.Service;

import com.ecom.payment.dto.PaymentRequest;
import com.ecom.payment.dto.PaymentResponse;
import com.ecom.payment.dto.PaymentStatusUpdateRequest;
import com.ecom.payment.entity.Payment;
import com.ecom.payment.exception.PaymentNotFoundException;
import com.ecom.payment.mapper.PaymentMapper;
import com.ecom.payment.repository.PaymentRepository;
import com.ecom.payment.service.PaymentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService{
	
	private final PaymentRepository paymentRepository;
	private final PaymentMapper paymentMapper;
	
	@Override
	public PaymentResponse createPayment(PaymentRequest paymentReq) {
		Payment payment = paymentMapper.toEntity(paymentReq);
		Payment createdPayment = paymentRepository.save(payment);
		
		return paymentMapper.toResponse(createdPayment);
	}

	@Override
	public PaymentResponse getPaymentByOrderId(String orderId) {
		Payment payment = paymentRepository.findByOrderId(orderId)
						.orElseThrow(()-> new PaymentNotFoundException("Payment not found for this order : "+orderId));
		return paymentMapper.toResponse(payment);
	}

	@Override
	public PaymentResponse updatePaymentStatus(Long paymentId, PaymentStatusUpdateRequest request) {
		Payment payment = paymentRepository.findById(paymentId)
			.orElseThrow(()-> new PaymentNotFoundException("Payment not found with this payment id "+paymentId));
		payment.setPaymentStatus(request.getPaymentStatus()); 
		return paymentMapper.toResponse(payment);
	}
	
}
