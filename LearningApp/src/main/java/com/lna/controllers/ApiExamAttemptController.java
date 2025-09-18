/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.ExamAttempt;
import com.lna.pojo.User;
import com.lna.services.ExamAttemptService;
import com.lna.services.UserService;
import java.security.Principal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LAPTOP
 */

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiExamAttemptController {

    @Autowired
    private ExamAttemptService examAttemptService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/secure/exam-attempts")
    @ResponseStatus(HttpStatus.CREATED)
    public void addExamAttempt(@RequestBody ExamAttempt examAttempt) {
        this.examAttemptService.addExamAttempt(examAttempt);
    }
    
    
    @GetMapping("/exam-attempts/{userId}")
    public ResponseEntity<List<ExamAttempt>> getExamAttemptsByUserId(@PathVariable(value = "userId") int userId) {
        return ResponseEntity.ok(this.examAttemptService.getExamAttemptsByUserId(userId));
    }
}
