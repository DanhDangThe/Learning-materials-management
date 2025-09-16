package com.lna.repositories.impl;

import com.lna.pojo.ChatMessage;
import com.lna.repositories.ChatMessageRepository;
import java.util.List;
import jakarta.persistence.Query;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class ChatMessageRepositoryImpl implements ChatMessageRepository {

    @Autowired
    private LocalSessionFactoryBean sessionFactory;

    @Override
    public ChatMessage getMessageById(Integer id) {
        Session s = sessionFactory.getObject().getCurrentSession();
        Query q = s.createNamedQuery("ChatMessage.findById", ChatMessage.class);
        q.setParameter("id", id);
        return (ChatMessage) q.getSingleResult();
    }

    @Override
    public List<ChatMessage> getMessagesByClassroom(Integer classroomId) {
        Session s = sessionFactory.getObject().getCurrentSession();
        Query q = s.createNamedQuery("ChatMessage.findByClassroom", ChatMessage.class);
        q.setParameter("classroomId", classroomId);
        return q.getResultList();
    }

    @Override
    public ChatMessage addMessage(ChatMessage msg) {
        Session s = sessionFactory.getObject().getCurrentSession();
        s.persist(msg);
        return msg;
    }

    @Override
    public void deleteMessage(Integer id) {
        Session s = sessionFactory.getObject().getCurrentSession();
        ChatMessage m = s.get(ChatMessage.class, id);
        if (m != null) {
            s.delete(m);
        }
    }
}
