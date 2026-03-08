package com.leedtech.fee_payment.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class FeePaymentRequest {

    private String studentNumber;
    private BigDecimal paymentAmount;
    private LocalDate paymentDate;

    public String getStudentNumber() {
        return studentNumber;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }
}