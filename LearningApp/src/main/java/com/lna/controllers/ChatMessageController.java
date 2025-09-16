package com.lna.controllers;

import com.lna.pojo.ChatMessage;
import com.lna.pojo.Classroom;
import com.lna.pojo.User;
import com.lna.services.ChatMessageService;
import com.lna.services.ClassroomService;
import com.lna.services.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.lna.pojo.User;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/admin/chat")
public class ChatMessageController {

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private ClassroomService classroomService;

    @Autowired
    private UserService userService;

    // Xem chat trong lớp
    @GetMapping("/{classroomId}")
    public String chatRoom(@PathVariable("classroomId") Integer classroomId,
                           Model model) {
        Classroom classroom = classroomService.getClassroomById(classroomId);
        List<ChatMessage> messages = chatMessageService.getMessagesByClassroom(classroomId);

        model.addAttribute("classroom", classroom);
        model.addAttribute("messages", messages);
        model.addAttribute("newMessage", new ChatMessage());

        return "chat-manager"; // file Thymeleaf
    }



@PostMapping("/{classroomId}/send")
public String sendMessage(@PathVariable("classroomId") Integer classroomId,
                          @RequestParam("message") String message) {

    // Lấy authentication hiện tại
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    String username = auth.getName(); // username của user đang login

    // Load entity User từ DB
    User u = userService.getUserByUsername(username);

    if (u == null) {
        // Nếu user không tồn tại trong DB, redirect về login
        return "redirect:/login";
    }

    // Lấy classroom
    Classroom c = classroomService.getClassroomById(classroomId);

    // Tạo ChatMessage mới
    ChatMessage chatMessage = new ChatMessage();
    chatMessage.setMessage(message);
    chatMessage.setClassroomId(c);
    chatMessage.setSenderId(u);
    chatMessage.setSentAt(new Date());

    // Lưu vào DB
    chatMessageService.addMessage(chatMessage);

    return "redirect:/admin/chat/" + classroomId;
}



}
