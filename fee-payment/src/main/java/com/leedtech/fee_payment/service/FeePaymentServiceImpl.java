package com.leedtech.fee_payment.service;

import com.leedtech.fee_payment.model.*;
import com.leedtech.fee_payment.repository.StudentRepository;
import com.leedtech.fee_payment.util.DateUtil;
import com.leedtech.fee_payment.util.IncentiveCalculator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class FeePaymentServiceImpl implements FeePaymentService {

    private final StudentRepository repository;

    public FeePaymentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public FeePaymentResponse processPayment(FeePaymentRequest request) {

        if (request.getPaymentAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Payment must be greater than zero");
        }

        StudentAccount account =
                repository.findByStudentNumber(request.getStudentNumber());

        BigDecimal previousBalance = account.getBalance();

        LocalDate paymentDate =
                request.getPaymentDate() != null ? request.getPaymentDate() : LocalDate.now();

        BigDecimal rate =
                IncentiveCalculator.calculateRate(request.getPaymentAmount());

        BigDecimal incentive =
                request.getPaymentAmount().multiply(rate);

        BigDecimal reduction =
                request.getPaymentAmount().add(incentive);

        BigDecimal newBalance =
                previousBalance.subtract(reduction);

        account.setBalance(newBalance);

        repository.save(account);

        LocalDate nextDueDate = paymentDate.plusDays(90);
        nextDueDate = DateUtil.adjustWeekend(nextDueDate);

        FeePaymentResponse response = new FeePaymentResponse();

        response.setStudentNumber(account.getStudentNumber());
        response.setPreviousBalance(previousBalance);
        response.setPaymentAmount(request.getPaymentAmount());
        response.setIncentiveRate(rate);
        response.setIncentiveAmount(incentive);
        response.setNewBalance(newBalance);
        response.setNextPaymentDueDate(nextDueDate);

        return response;
    }
}