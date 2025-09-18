/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.pojo.ExamAttempt;
import com.lna.repositories.ExamAttemptRepository;
import com.lna.services.ExamAttemptService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAPTOP
 */
@Service
public class ExamAttemptServiceImpl implements ExamAttemptService {

    @Autowired
    private ExamAttemptRepository examAttemptRepo;
    
    
    

    @Override
    public void addExamAttempt(ExamAttempt examAttempt) {
        this.examAttemptRepo.add(examAttempt);
    }

    @Override
    public List<ExamAttempt> getExamAttemptsByUserId(int userId) {
        return this.examAttemptRepo.getExamAttemptsByUserId(userId);
        }
    
    
}
