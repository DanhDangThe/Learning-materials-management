/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.Material;
import com.lna.repositories.MaterialRepository;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Date;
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
public class MaterialRepositoryImpl implements MaterialRepository {

    private static final int PAGE_SIZE = 6;
    @Autowired
    private LocalSessionFactoryBean factory;

    @Override
    public List<Material> getMaterials(Map<String, String> params) {
        Session s = this.factory.getObject().getCurrentSession();
        CriteriaBuilder b = s.getCriteriaBuilder();
        CriteriaQuery<Material> q = b.createQuery(Material.class);
        Root root = q.from(Material.class);
        q.select(root);
        if (params != null) {
            List<Predicate> predicates = new ArrayList<>();

            String kw = params.get("kw");
            if (kw != null && !kw.isEmpty()) {
                predicates.add(b.like(root.get("name"), String.format("%%%s%%", kw)));
            }

            String topicId = params.get("topicId");
            if (topicId != null && !topicId.isEmpty()) {
                predicates.add(b.equal(root.get("topicId").get("id"), Integer.parseInt(topicId)));
            }
            String levelId = params.get("levelId");
            if (levelId != null && !levelId.isEmpty()) {
                predicates.add(
                        b.equal(root.get("levelId").get("id"), Integer.parseInt(levelId))
                );
            }

            String uploaderId = params.get("uploaderId");
            if (uploaderId != null && !uploaderId.isEmpty()) {
                predicates.add(b.equal(root.get("uploaderId").get("id"), Integer.parseInt(uploaderId)));
            }

            if (!predicates.isEmpty()) {
                q.where(predicates.toArray(new Predicate[0]));
            }
        }
        Query query = s.createQuery(q);

        if (params != null && params.containsKey("page")) {
            int page = Integer.parseInt(params.get("page"));
            int start = (page - 1) * PAGE_SIZE;

            query.setMaxResults(PAGE_SIZE);
            query.setFirstResult(start);
        }

        return query.getResultList();
    }

    @Override
    public void addOrUpdatdeMaterial(Material m) {
        Session s = this.factory.getObject().getCurrentSession();
        Date now = new Date();
        if (m.getId() == null) {
            m.setUploadedAt(now);
            m.setUpdatedAt(now);
            s.persist(m);
        } else {
            m.setUpdatedAt(now);
            s.merge(m);
        }
    }

    @Override
    public Material getMaterialById(int id) {
        Session s = this.factory.getObject().getCurrentSession();
        return s.get(Material.class, id);
    }
    
    @Override
    public void deleteMaterial(int id) {
        Session s = this.factory.getObject().getCurrentSession();
        Material m = this.getMaterialById(id);
        s.remove(m);
    }

}
