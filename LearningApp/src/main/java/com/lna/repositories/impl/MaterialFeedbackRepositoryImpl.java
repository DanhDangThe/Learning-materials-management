/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.MaterialFeedback;
import com.lna.repositories.MaterialFeedbackRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * Repository implementation for MaterialFeedback entity.
 * Handles CRUD operations using EntityManager.
 * 
 * @author danhv
 */
@Repository
@Transactional
public class MaterialFeedbackRepositoryImpl implements MaterialFeedbackRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<MaterialFeedback> getFeedbacksByMaterialId(int materialId) {
        return entityManager.createQuery(
                "SELECT f FROM MaterialFeedback f WHERE f.materialId.id = :materialId",
                MaterialFeedback.class)
            .setParameter("materialId", materialId)
            .getResultList();
    }

    @Override
    public void saveFeedback(MaterialFeedback feedback) {
        // Nếu type null thì set mặc định để tránh lỗi Hibernate
        if (feedback.getType() == null || feedback.getType().trim().isEmpty()) {
            feedback.setType("COMMENT"); // giá trị mặc định, có thể đổi sang RATING/NOTE...
        }

        if (feedback.getId() == null) {
            entityManager.persist(feedback);
        } else {
            entityManager.merge(feedback);
        }
    }

    @Override
    public void deleteFeedback(int id) {
        MaterialFeedback f = entityManager.find(MaterialFeedback.class, id);
        if (f != null) {
            entityManager.remove(f);
        }
    }
}