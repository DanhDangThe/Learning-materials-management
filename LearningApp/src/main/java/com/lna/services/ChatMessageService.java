/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.services;

import com.lna.pojo.ChatMessage;
import java.util.List;

/**
 *
 * @author aicon
 */
public interface ChatMessageService {
    List<ChatMessage> getMessagesByClassroom(Integer classroomId);
    ChatMessage addMessage(ChatMessage msg);
}