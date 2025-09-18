/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.Answer;
import com.lna.pojo.Question;
import com.lna.services.AnswerService;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lna.services.QuestionService;

/**
 *
 * @author LAPTOP
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiQuestionAnswerController {

    @Autowired
    private QuestionService questionService;
    
    @Autowired
    private AnswerService answerService;
    
    @GetMapping("/questions/{examId}")
    public List<Question> getQuestionsByExam(@PathVariable(value = "examId") int examId) {
        return questionService.getQuestionsByExamId(examId);
    }

    @GetMapping("/answers/{questionId}")
    public List<Answer> getAnswersByQuestion(@PathVariable(value = "questionId") int questionId) {
        return answerService.getAnswerByQs(questionId);
    }

}
