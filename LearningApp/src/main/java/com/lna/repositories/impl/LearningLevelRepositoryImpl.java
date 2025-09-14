/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.LearningLevel;
import com.lna.repositories.LearningLevelRepository;
import jakarta.persistence.Query;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LAPTOP
 */
@Repository
@Transactional
public class LearningLevelRepositoryImpl implements LearningLevelRepository{
    @Autowired
    private LocalSessionFactoryBean factory;
    
    
    @Override
    public List<LearningLevel> getLevels(){
        Session s = this.factory.getObject().getCurrentSession();
        Query q = s.createQuery("FROM LearningLevel", LearningLevel.class);
        return q.getResultList();
    }
}
