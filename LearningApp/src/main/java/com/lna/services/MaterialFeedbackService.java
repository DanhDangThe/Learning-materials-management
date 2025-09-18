package com.lna.services;

import com.lna.pojo.MaterialFeedback;
import java.util.List;
import java.util.Map;

public interface MaterialFeedbackService {
    List<MaterialFeedback> getFeedbacksByMaterialId(int materialId);
    void saveFeedback(MaterialFeedback feedback);
    void deleteFeedback(int id);

    Object getFeedbacks(Map<String, String> params);

    void addFeedback(int materialId, MaterialFeedback feedback);

    List<MaterialFeedback> getFeedbacksByMaterial(int materialId);
}
