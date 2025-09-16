/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.Classroom;
import com.lna.repositories.ClassroomRepository;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class ClassroomRepositoryImpl implements ClassroomRepository {

    @Autowired
    private LocalSessionFactoryBean sessionFactory;

    @Override
    public Classroom getClassroomById(Integer id) {
        Session session = sessionFactory.getObject().getCurrentSession();
        return session.get(Classroom.class, id);
    }

    @Override
    public List<Classroom> getAllClassrooms() {
        Session session = sessionFactory.getObject().getCurrentSession();
        return session.createQuery("FROM Classroom", Classroom.class).getResultList();
    }

    @Override
    public Classroom addClassroom(Classroom c) {
        Session session = sessionFactory.getObject().getCurrentSession();
        session.persist(c);
        return c;
    }

    @Override
    public void updateClassroom(Classroom c) {
        Session session = sessionFactory.getObject().getCurrentSession();
        session.update(c);
    }

    @Override
    public void deleteClassroom(Integer id) {
        Session session = sessionFactory.getObject().getCurrentSession();
        Classroom c = session.get(Classroom.class, id);
        if (c != null) {
            session.delete(c);
        }
    }
}

