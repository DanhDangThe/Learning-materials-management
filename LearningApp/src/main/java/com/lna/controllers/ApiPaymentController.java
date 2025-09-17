package com.lna.controllers;

import com.lna.configs.VnPayConfig;
import com.lna.pojo.Classroom;
import com.lna.pojo.Enrollment;
import com.lna.pojo.Payment;
import com.lna.pojo.User;
import com.lna.repositories.ClassroomRepository;
import com.lna.repositories.PaymentRepository;
import com.lna.services.EnrollmentService;
import com.lna.services.PaymentService;
import com.lna.services.UserService;
import com.lna.utils.VNPayUtils;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.Date;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/enrollment-payment")
public class ApiPaymentController {

    @Autowired
    private VnPayConfig vnPayConfig;

    @Autowired
    private UserService userService;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private ClassroomRepository classroomRepository;

    /**
     * Tạo payment cho enrollment
     */
    @PostMapping("/create")
    @ResponseBody
    public ResponseEntity<?> createEnrollmentPayment(@RequestParam("classroomId") Integer classroomId) {
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            User user = userService.getUserByUsername(username);
            if (user == null) {
                return ResponseEntity.status(401).body(Map.of("error", "User không tồn tại"));
            }

            Classroom classroom = classroomRepository.getClassroomById(classroomId);
            if (classroom == null) {
                return ResponseEntity.status(404).body(Map.of("error", "Classroom không tồn tại"));
            }

            Enrollment enrollment = enrollmentService.getEnrollmentByUserAndClassroom(user, classroom);
            if (enrollment == null) {
                enrollment = enrollmentService.createEnrollment(user, classroom);
            }

            // Tạo transaction code
            String transactionCode = String.valueOf(System.currentTimeMillis());

            // Tạo payment PENDING
            Payment payment = paymentService.payEnrollment(enrollment, "VNPay", transactionCode);
            payment.setPaymentDate(null);
            payment.setStatus("PENDING");

            paymentRepository.save(payment);

            return ResponseEntity.ok(Map.of("transactionCode", payment.getTransactionCode()));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Tạo URL VNPay cho payment đã tạo
     */
    @PostMapping("/create-vnpay-url")
    @ResponseBody
    public ResponseEntity<String> createVNPayUrl(@RequestParam("transactionCode") String transactionCode) {
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            Payment payment = paymentRepository.findByTransactionCode(transactionCode);

            if (payment == null || payment.getEnrollmentId() == null
                    || payment.getEnrollmentId().getStudentId() == null
                    || !payment.getEnrollmentId().getStudentId().getUsername().equals(username)) {
                return ResponseEntity.status(404).body("Không tìm thấy phiếu thanh toán hoặc không có quyền");
            }

            if ("APPROVED".equals(payment.getStatus())) {
                return ResponseEntity.badRequest().body("Phiếu thanh toán đã được xử lý trước đó");
            }

            long amountForGateway = payment.getTotalAmount().longValue();

            String paymentUrl = VNPayUtils.generateVNPayUrl(
                    vnPayConfig.getTmnCode(),
                    vnPayConfig.getHashSecret(),
                    vnPayConfig.getVnpayUrl(),
                    vnPayConfig.getReturnUrl(),
                    amountForGateway,
                    "Thanh toán dịch vụ",
                    transactionCode
            );

            System.out.println("DEBUG VNPay URL: " + paymentUrl);
            return ResponseEntity.ok(paymentUrl);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    /**
     * Callback VNPay sau khi thanh toán
     */
    @GetMapping("/vnpay-return")
    public String getPaymentResult(HttpServletRequest request) {
        try {
            String vnp_TxnRef = request.getParameter("vnp_TxnRef");
            String vnp_ResponseCode = request.getParameter("vnp_ResponseCode");

            if (!"00".equals(vnp_ResponseCode)) {
                String message = URLEncoder.encode(
                        "Giao dịch không thành công! Mã phản hồi: " + vnp_ResponseCode, "UTF-8");
                return "redirect:http://localhost:3000/enrollment-payment/result?status=failed&message=" + message;
            }

            Payment payment = paymentRepository.findByTransactionCode(vnp_TxnRef);
            if (payment == null) {
                String message = URLEncoder.encode("Không tìm thấy giao dịch!", "UTF-8");
                return "redirect:http://localhost:3000/enrollment-payment/result?status=error&message=" + message;
            }

            Date now = new Date();
            payment.setStatus("APPROVED");
            payment.setPaymentDate(now);
            paymentRepository.updateStatus(vnp_TxnRef, "APPROVED", now);

            return "redirect:http://localhost:3000/enrollment-payment/result?status=success"
                    + "&amount=" + payment.getTotalAmount()
                    + "&transactionCode=" + vnp_TxnRef
                    + "&paymentDate=" + payment.getPaymentDate().getTime();

        } catch (Exception e) {
            e.printStackTrace();
            String message = "";
            try {
                message = URLEncoder.encode("Lỗi xử lý kết quả giao dịch: " + e.getMessage(), "UTF-8");
            } catch (Exception ex) {
            }
            return "redirect:http://localhost:3000/enrollment-payment/result?status=error&message=" + message;
        }
    }
}
