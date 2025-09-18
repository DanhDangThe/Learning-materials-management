/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.repositories;

import com.lna.pojo.Answer;
import java.util.List;

/**
 *
 * @author LAPTOP
 */
public interface AnswerRepository {
    public List<Answer> getAnswersByQuestionId(int questionId);
}
