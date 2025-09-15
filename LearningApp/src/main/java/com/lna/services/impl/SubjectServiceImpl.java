/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.pojo.Subject;
import com.lna.repositories.SubjectRepository;
import com.lna.services.SubjectService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAPTOP
 */
@Service
public class SubjectServiceImpl implements SubjectService{
    
    @Autowired
    private SubjectRepository subRepo;
    
    @Override
    public List<Subject> getSubs() {
        return this.subRepo.getSubs();
    }
    
}
