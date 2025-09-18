/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.Answer;
import com.lna.pojo.Question;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.lna.repositories.QuestionRepository;

/**
 *
 * @author LAPTOP
 */
@Repository
@Transactional
public class QuestionRepositoryImpl implements QuestionRepository{

    @Autowired
    private LocalSessionFactoryBean factory;
    
    @Override
    public List<Question> getQuestionsByExamId(int examId) {
        Session s = this.factory.getObject().getCurrentSession();
        Query q = s.createQuery("FROM Question q WHERE q.examId.id = :examId", Question.class);
        q.setParameter("examId", examId);
        return q.getResultList();
    }
    
    
}
