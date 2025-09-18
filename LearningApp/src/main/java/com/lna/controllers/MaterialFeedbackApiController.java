/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.MaterialFeedback;
import com.lna.services.MaterialFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MaterialFeedbackApiController {

    @Autowired
    private MaterialFeedbackService feedbackService;

    // Lấy danh sách feedback theo tài liệu
    @GetMapping("/materials/{materialId}/feedbacks")
    public List<MaterialFeedback> getFeedbacks(@PathVariable("materialId") int materialId) {
        return feedbackService.getFeedbacksByMaterial(materialId);
    }

    // Thêm feedback mới cho tài liệu
    @PostMapping("/materials/{materialId}/feedbacks")
    public void addFeedback(@PathVariable("materialId") int materialId,
                            @RequestBody MaterialFeedback feedback) {
        feedbackService.addFeedback(materialId, feedback);
    }
}
