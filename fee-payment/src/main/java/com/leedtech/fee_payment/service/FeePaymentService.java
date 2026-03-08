package com.leedtech.fee_payment.service;

import com.leedtech.fee_payment.model.FeePaymentRequest;
import com.leedtech.fee_payment.model.FeePaymentResponse;

public interface FeePaymentService {

    FeePaymentResponse processPayment(FeePaymentRequest request);
}