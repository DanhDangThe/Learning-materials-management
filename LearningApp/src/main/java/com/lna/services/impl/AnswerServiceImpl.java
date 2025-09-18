/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.pojo.Answer;
import com.lna.repositories.AnswerRepository;
import com.lna.services.AnswerService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAPTOP
 */
@Service
public class AnswerServiceImpl implements AnswerService {

    @Autowired
    private AnswerRepository answerRepository;
    
    public List<Answer> getAnswerByQs(int id){
        return this.answerRepository.getAnswersByQuestionId(id);
    }
}
