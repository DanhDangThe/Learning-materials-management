/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.ExamAttempt;
import com.lna.repositories.ExamAttemptRepository;
import com.lna.repositories.UserRepository;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LAPTOP
 */
@Repository
@Transactional
public class ExamAttemptRepositoryImpl implements ExamAttemptRepository {

    @Autowired
    private LocalSessionFactoryBean factory;

    @Autowired
    private UserRepository userRepo;

    @Override
    public void add(ExamAttempt examAttempt) {
        Session s = this.factory.getObject().getCurrentSession();
        ExamAttempt e = new ExamAttempt();
        e.setExamName(examAttempt.getExamName());
        e.setCorrectCount(examAttempt.getCorrectCount());
        e.setTotalQuestions(examAttempt.getTotalQuestions());

        e.setUserId(this.userRepo.getUserByUsername(SecurityContextHolder.getContext().getAuthentication().getName()));
        s.persist(e);
    }
    
    @Override
     public List<ExamAttempt> getExamAttemptsByUserId(int userId) {
        Session s = this.factory.getObject().getCurrentSession();
        return s.createQuery("FROM ExamAttempt e WHERE e.userId.id = :uid", ExamAttempt.class)
                .setParameter("uid", userId)
                .getResultList();
    }

}
