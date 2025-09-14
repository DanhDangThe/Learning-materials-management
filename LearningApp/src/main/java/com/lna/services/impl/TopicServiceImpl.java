/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.pojo.Topic;
import com.lna.repositories.TopicRepository;
import com.lna.services.TopicService;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAPTOP
 */
@Service
public class TopicServiceImpl implements TopicService{
    
    @Autowired
    private TopicRepository TopRepo;

    @Override
    public List<Topic> getTopics(Map<String, String> params) {
        return this.TopRepo.getTopics(params);
        }
    
    
            
}
