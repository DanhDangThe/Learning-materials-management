/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.Topic;
import com.lna.repositories.TopicRepository;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
public class TopicRepositoryImpl implements TopicRepository{
     @Autowired
    private LocalSessionFactoryBean factory;
     
     @Override
    public List<Topic> getTopics(Map<String, String> params) {
    Session s = this.factory.getObject().getCurrentSession();
    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<Topic> cq = cb.createQuery(Topic.class);
    Root<Topic> root = cq.from(Topic.class);
    cq.select(root);

    if (params != null) {
        List<Predicate> predicates = new ArrayList<>();

        String subjectId = params.get("subjectId");
        if (subjectId != null && !subjectId.isEmpty()) {
            predicates.add(cb.equal(root.get("subjectId").get("id"), Integer.parseInt(subjectId)));
        }
        

        String kw = params.get("kw");
        if (kw != null && !kw.isEmpty()) {
            predicates.add(cb.like(root.get("name"), "%" + kw + "%"));
        }

        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
    }

    Query query = s.createQuery(cq);


    return query.getResultList();
}
    
    
}
