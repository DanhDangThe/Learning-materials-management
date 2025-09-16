/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;


import com.lna.pojo.ChatMessage;
import com.lna.repositories.ChatMessageRepository;
import com.lna.services.ChatMessageService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author aicon
 */
@Service
@Transactional
public class ChatMessageServiceImpl implements ChatMessageService {

    @Autowired
    private ChatMessageRepository chatMessageRepo;

    @Override
    public List<ChatMessage> getMessagesByClassroom(Integer classroomId) {
        return chatMessageRepo.getMessagesByClassroom(classroomId);
    }

    @Override
    public ChatMessage addMessage(ChatMessage msg) {
        return chatMessageRepo.addMessage(msg);
    }

}
