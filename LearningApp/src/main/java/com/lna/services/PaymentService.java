/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services;


import com.lna.pojo.Enrollment;
import com.lna.pojo.Payment;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
/**
 *
 * @author aicon
 */
public interface PaymentService {
    Payment payEnrollment(Enrollment enrollment, String method, String transactionCode);
    List<Payment> getPaymentsByEnrollment(Enrollment enrollment);
}



