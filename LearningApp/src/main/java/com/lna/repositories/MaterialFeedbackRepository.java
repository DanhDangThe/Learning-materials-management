/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.repositories;

/**
 *
 * @author danhv
 */
import com.lna.pojo.MaterialFeedback;
import java.util.List;

public interface MaterialFeedbackRepository {
    List<MaterialFeedback> getFeedbacksByMaterialId(int materialId);
    void saveFeedback(MaterialFeedback feedback);
    void deleteFeedback(int id);
}