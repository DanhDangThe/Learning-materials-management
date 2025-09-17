/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.Classroom;
import com.lna.pojo.User;
import com.lna.services.ClassroomService;
import com.lna.services.UserService;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/classroom")
public class ClassroomController {

    @Autowired
    private ClassroomService classroomService;

    @Autowired
    private UserService userService;

    // Hiển thị danh sách lớp
    @GetMapping
    public String listClassrooms(Model model) {
        List<Classroom> classrooms = classroomService.getAllClassrooms();
        List<User> teachers = userService.getUsersByRole("ROLE_ADMIN"); // load giáo viên
        model.addAttribute("classrooms", classrooms);
        model.addAttribute("teachers", teachers);
        model.addAttribute("newClassroom", new Classroom());
        return "classroom-manager";
    }

    // Thêm lớp mới
    @PostMapping("/add")
    public String addClassroom(@ModelAttribute("newClassroom") Classroom classroom) {
        // đảm bảo giá tiền >= 0
        if (classroom.getPrice() == null) {
            classroom.setPrice(BigDecimal.ZERO);
        }
        classroomService.addClassroom(classroom);
        return "redirect:/admin/classroom";
    }

    // Xóa lớp
    @GetMapping("/delete/{id}")
    public String deleteClassroom(@PathVariable("id") Integer id) {
        classroomService.deleteClassroom(id);
        return "redirect:/admin/classroom";
    }
}
