package com.leedtech.fee_payment.util;

import java.math.BigDecimal;

public class IncentiveCalculator {

    public static BigDecimal calculateRate(BigDecimal amount) {

        if (amount.compareTo(new BigDecimal("100000")) < 0)
            return new BigDecimal("0.01");

        if (amount.compareTo(new BigDecimal("500000")) < 0)
            return new BigDecimal("0.03");

        return new BigDecimal("0.05");
    }
}