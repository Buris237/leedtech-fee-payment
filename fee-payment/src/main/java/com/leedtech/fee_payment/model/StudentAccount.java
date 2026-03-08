package com.leedtech.fee_payment.model;

import java.math.BigDecimal;

public class StudentAccount {

    private String studentNumber;
    private BigDecimal balance;

    public StudentAccount(String studentNumber, BigDecimal balance) {
        this.studentNumber = studentNumber;
        this.balance = balance;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}