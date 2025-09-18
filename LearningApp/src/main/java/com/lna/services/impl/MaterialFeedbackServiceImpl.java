package com.lna.services.impl;

import com.lna.pojo.MaterialFeedback;
import com.lna.repositories.MaterialFeedbackRepository;
import com.lna.services.MaterialFeedbackService;
import com.lna.services.MaterialService;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MaterialFeedbackServiceImpl implements MaterialFeedbackService {

    @Autowired
    private MaterialFeedbackRepository feedbackRepository;

    @Autowired
    private MaterialService materialService;

    @Override
    public List<MaterialFeedback> getFeedbacksByMaterialId(int materialId) {
        return feedbackRepository.getFeedbacksByMaterialId(materialId);
    }

    @Override
    public void saveFeedback(MaterialFeedback feedback) {
        feedbackRepository.saveFeedback(feedback);
    }

    @Override
    public void deleteFeedback(int id) {
        feedbackRepository.deleteFeedback(id);
    }

    @Override
    public void addFeedback(int materialId, MaterialFeedback feedback) {
        var material = materialService.getMaterialById(materialId);
        if (material == null) {
            throw new RuntimeException("Material not found with id " + materialId);
        }

        // Gắn material vào feedback
        feedback.setMaterialId(material);

        // TODO: gắn User (lấy từ SecurityContext hoặc token)
        // feedback.setUser(currentUser);
        feedback.setCreatedAt(new Date());
        // Gắn createdDate
        

        // Nếu type null thì set mặc định
        if (feedback.getType() == null || feedback.getType().trim().isEmpty()) {
            feedback.setType("COMMENT");
        }

        feedbackRepository.saveFeedback(feedback);
    }

    @Override
    public List<MaterialFeedback> getFeedbacksByMaterial(int materialId) {
        return feedbackRepository.getFeedbacksByMaterialId(materialId);
    }

    @Override
    public Object getFeedbacks(Map<String, String> params) {
        // Có thể implement filter sau
        return null;
    }
}
