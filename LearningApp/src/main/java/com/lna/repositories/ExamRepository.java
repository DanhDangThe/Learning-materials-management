/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.repositories;

import com.lna.pojo.Exam;
import java.util.List;

/**
 *
 * @author LAPTOP
 */
public interface ExamRepository {
    List<Exam> getExams();
    Exam getExamById(int id);
}
