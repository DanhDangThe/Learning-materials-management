/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.repositories;

/**
 *
 * @author aicon
 */
import com.lna.pojo.Classroom;
import java.util.List;

public interface ClassroomRepository {
    Classroom getClassroomById(Integer id);
    List<Classroom> getAllClassrooms();
    Classroom addClassroom(Classroom c);
    void updateClassroom(Classroom c);
    void deleteClassroom(Integer id);
}
