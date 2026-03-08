package com.leedtech.fee_payment.util;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class DateUtil {

    public static LocalDate adjustWeekend(LocalDate date) {

        if (date.getDayOfWeek() == DayOfWeek.SATURDAY)
            return date.plusDays(2);

        if (date.getDayOfWeek() == DayOfWeek.SUNDAY)
            return date.plusDays(1);

        return date;
    }
}