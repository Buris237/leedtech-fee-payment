package com.leedtech.fee_payment.controller;

import com.leedtech.fee_payment.model.FeePaymentRequest;
import com.leedtech.fee_payment.model.FeePaymentResponse;
import com.leedtech.fee_payment.service.FeePaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FeePaymentController {

    private final FeePaymentService service;

    public FeePaymentController(FeePaymentService service) {
        this.service = service;
    }

    @PostMapping("/one-time-fee-payment")
    public FeePaymentResponse processPayment(@RequestBody FeePaymentRequest request) {

        return service.processPayment(request);
    }
}