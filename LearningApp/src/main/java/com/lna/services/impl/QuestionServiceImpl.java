/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.pojo.Answer;
import com.lna.pojo.Question;
import com.lna.repositories.AnswerRepository;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lna.repositories.QuestionRepository;
import com.lna.services.QuestionService;
import org.hibernate.Hibernate;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LAPTOP
 */
@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    
    @Override
    public List<Question> getQuestionsByExamId(int examId) {
        return this.questionRepository.getQuestionsByExamId(examId);
    }

}
