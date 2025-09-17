package com.lna.repositories.impl;

import com.lna.pojo.Classroom;
import com.lna.pojo.Enrollment;
import com.lna.pojo.User;
import com.lna.repositories.EnrollmentRepository;
import java.util.List;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EnrollmentRepositoryImpl implements EnrollmentRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public Enrollment addEnrollment(Enrollment e) {
        sessionFactory.getCurrentSession().persist(e);
        return e;
    }

    @Override
    public List<Enrollment> getEnrollmentsByClassroom(Integer classroomId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Enrollment e WHERE e.classroomId.id = :cid", Enrollment.class)
                .setParameter("cid", classroomId)
                .list();
    }

    @Override
    public List<Enrollment> getEnrollmentsByUser(Integer userId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Enrollment e WHERE e.studentId.id = :uid", Enrollment.class)
                .setParameter("uid", userId)
                .list();
    }
    @Override
    public Enrollment findByUserAndClassroom(User user, Classroom classroom) {
        String hql = "FROM Enrollment e WHERE e.studentId = :user AND e.classroomId = :classroom";
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Enrollment.class)
                .setParameter("user", user)
                .setParameter("classroom", classroom)
                .uniqueResult();
    }
}
