/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.Exam;
import com.lna.repositories.ExamRepository;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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
public class ExamRepositoryImpl implements ExamRepository {

    @Autowired
    private LocalSessionFactoryBean factory;

    @Override
    public List<Exam> getExams() {
        Session s = this.factory.getObject().getCurrentSession();
        Query q = s.createQuery("FROM Exam", Exam.class);
        return q.getResultList();
    }

    @Override
    public Exam getExamById(int id) {
        Session s = this.factory.getObject().getCurrentSession();
        return s.get(Exam.class, id);
    }
    

}
