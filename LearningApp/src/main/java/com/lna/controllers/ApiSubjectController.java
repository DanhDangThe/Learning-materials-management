/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.Subject;
import com.lna.services.SubjectService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LAPTOP
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiSubjectController {
    @Autowired
    private SubjectService subjService;
    
    @GetMapping("/subjects")
    public ResponseEntity<List<Subject>> list(){
        return new ResponseEntity<>(this.subjService.getSubs(), HttpStatus.OK);
    }
}
