/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.services;

import com.lna.pojo.Answer;
import java.util.List;

/**
 *
 * @author LAPTOP
 */
public interface AnswerService {
    List<Answer> getAnswerByQs(int id);
}
