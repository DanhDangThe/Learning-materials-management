/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.ChatMessage;
import com.lna.pojo.Classroom;
import com.lna.pojo.Enrollment;
import com.lna.pojo.User;
import com.lna.services.ChatMessageService;
import com.lna.services.ClassroomService;
import com.lna.services.EnrollmentService;
import com.lna.services.UserService;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author aicon
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiClassroomController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private ClassroomService classroomService;

    @Autowired
    private UserService userService;

    @Autowired
    private ChatMessageService chatMessageService;

    // Danh sách lớp
    @GetMapping("/classrooms")
    public List<Classroom> getAllClassrooms() {
        return classroomService.getAllClassrooms();
    }

    // Thêm user vào lớp
    @PostMapping("/classrooms/{classroomId}/add-user")
    public Enrollment addUserToClass(
            @PathVariable Integer classroomId,
            @RequestParam("studentId") Integer studentId // thêm tên tham số vào đây
    ) {
        return enrollmentService.addEnrollment(classroomId, studentId);
    }

    @GetMapping("/classrooms/user/{userId}")
    public List<Classroom> getClassroomsOfUser(@PathVariable Integer userId) {
        return enrollmentService.getClassroomsOfUser(userId);
    }

// Lấy tin nhắn của lớp
    @GetMapping("/classrooms/{classroomId}/messages")
    public List<ChatMessage> getMessages(@PathVariable Integer classroomId) {
        return chatMessageService.getMessagesByClassroom(classroomId);
    }

// Gửi tin nhắn vào lớp
    @PostMapping("/classrooms/{classroomId}/send")
    public ChatMessage sendMessage(
            @PathVariable Integer classroomId,
            @RequestParam("message") String message
    ) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User u = userService.getUserByUsername(username);

        if (u == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User không tồn tại");
        }

        Classroom c = classroomService.getClassroomById(classroomId);
        if (c == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Classroom không tồn tại");
        }

        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setMessage(message);
        chatMessage.setClassroomId(c);
        chatMessage.setSenderId(u);
        chatMessage.setSentAt(new Date());

        return chatMessageService.addMessage(chatMessage);
    }
}
