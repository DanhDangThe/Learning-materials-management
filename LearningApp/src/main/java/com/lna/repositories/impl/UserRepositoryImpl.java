/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.repositories.impl;

import com.lna.pojo.User;
import com.lna.repositories.UserRepository;
import jakarta.persistence.Query;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LAPTOP
 */
@Repository
@Transactional
public class UserRepositoryImpl implements UserRepository {

    @Autowired
    private LocalSessionFactoryBean factory;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

  @Override
public User getUserByUsername(String username) {
    Session s = this.factory.getObject().getCurrentSession();
    Query q = s.createNamedQuery("User.findByUsername", User.class);
    q.setParameter("username", username);

    try {
        return (User) q.getSingleResult();
    } catch (jakarta.persistence.NoResultException ex) {
        return null;
    }
}

    @Override
    public User getUserById(Integer id) {
        return factory.getObject().getCurrentSession().get(User.class, id);
    }

    @Override
    public User addUser(User u) {
        Session s = this.factory.getObject().getCurrentSession();
        s.persist(u);
        return u;
    }

    public boolean authenticate(String username, String password) {
        User u = this.getUserByUsername(username);

        return this.passwordEncoder.matches(password, u.getPassword());
    }

    @Override
    public List<User> getUsersByRole(String role) {
        Session s = factory.getObject().getCurrentSession();
        Query q = s.createNamedQuery("User.findByUserRole", User.class);
        q.setParameter("userRole", role);
        return q.getResultList();
    }

}
