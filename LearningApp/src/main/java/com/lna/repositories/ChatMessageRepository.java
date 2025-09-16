/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.repositories;

import com.lna.pojo.ChatMessage;
import java.util.List;

public interface ChatMessageRepository {
    ChatMessage getMessageById(Integer id);
    List<ChatMessage> getMessagesByClassroom(Integer classroomId);
    ChatMessage addMessage(ChatMessage msg);
    void deleteMessage(Integer id);
}
