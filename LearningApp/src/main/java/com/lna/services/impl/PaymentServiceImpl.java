package com.lna.services.impl;

import com.lna.pojo.Payment;
import com.lna.pojo.Enrollment;
import com.lna.repositories.PaymentRepository;
import com.lna.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    @Transactional
    public Payment payEnrollment(Enrollment enrollment, String method, String transactionCode) {
        Payment payment = new Payment();
        payment.setEnrollmentId(enrollment);
        // nếu lớp có price kiểu BigDecimal:
        payment.setTotalAmount(enrollment.getClassroomId().getPrice());
        payment.setMethod(method);
        payment.setTransactionCode(transactionCode);
        payment.setStatus("PENDING"); // tạo PENDING khi khởi tạo, APPROVED khi callback OK
        payment.setPaymentDate(null); // sẽ set sau khi callback

        // lưu payment (insert)
        Payment saved = paymentRepository.save(payment);

        // không vội update enrollment status ở đây — chờ callback VNPay xác nhận -> tránh mark PAID khi chưa hoàn tất
        return saved;
    }

    @Override
    public List<Payment> getPaymentsByEnrollment(Enrollment enrollment) {
        return paymentRepository.findByEnrollmentId(enrollment);
    }
}
