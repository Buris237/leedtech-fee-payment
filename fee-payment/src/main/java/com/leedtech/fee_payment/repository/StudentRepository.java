package com.leedtech.fee_payment.repository;

import com.leedtech.fee_payment.model.StudentAccount;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Repository
public class StudentRepository {

    private Map<String, StudentAccount> students = new HashMap<>();

    public StudentRepository() {
        students.put("ST123", new StudentAccount("ST123", new BigDecimal("800000")));
    }

    public StudentAccount findByStudentNumber(String studentNumber) {
        return students.get(studentNumber);
    }

    public void save(StudentAccount account) {
        students.put(account.getStudentNumber(), account);
    }
}