/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.pojo.Exam;
import com.lna.repositories.ExamRepository;
import com.lna.services.ExamService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAPTOP
 */
@Service
public class ExamServiceImpl implements ExamService{
    @Autowired
    private ExamRepository examRepo;

    @Override
    public List<Exam> getExams() {
        return this.examRepo.getExams();
    }

    @Override
    public Exam getExamById(int id) {
            return this.examRepo.getExamById(id);
    }
    
}
