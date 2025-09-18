/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.services;

import com.lna.pojo.ExamAttempt;
import java.util.List;

/**
 *
 * @author LAPTOP
 */
public interface ExamAttemptService {
    void addExamAttempt(ExamAttempt examAttempt);
    List<ExamAttempt> getExamAttemptsByUserId(int userId);
}
