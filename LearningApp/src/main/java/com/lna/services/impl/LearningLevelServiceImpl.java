/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.pojo.LearningLevel;
import com.lna.repositories.LearningLevelRepository;
import com.lna.services.LearningLevelService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAPTOP
 */
@Service
public class LearningLevelServiceImpl implements LearningLevelService{
    
    @Autowired
    private LearningLevelRepository levelRepo;

    @Override
    public List<LearningLevel> getLevels() {
        return this.levelRepo.getLevels();
    }
    
}
