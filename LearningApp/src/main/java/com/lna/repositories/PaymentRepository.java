package com.lna.repositories;

import com.lna.pojo.Enrollment;
import com.lna.pojo.Payment;
import java.util.Date;

import java.util.List;

public interface PaymentRepository {
    Payment save(Payment payment);
    List<Payment> findByEnrollmentId(Enrollment enrollment);
    Payment findByTransactionCode(String transactionCode);
    void updateStatus(String transactionCode, String status, Date paymentDate);
}

