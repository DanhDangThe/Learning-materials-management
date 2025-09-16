/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.pojo.Classroom;
import com.lna.repositories.ClassroomRepository;
import com.lna.services.ClassroomService;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClassroomServiceImpl implements ClassroomService {

    @Autowired
    private ClassroomRepository classroomRepository;

    @Override
    public Classroom getClassroomById(Integer id) {
        return classroomRepository.getClassroomById(id);
    }

    @Override
    public List<Classroom> getAllClassrooms() {
        return classroomRepository.getAllClassrooms();
    }

    @Override
    public Classroom addClassroom(Classroom c) {
       
         c.setCreatedAt(LocalDateTime.now()); 
        return classroomRepository.addClassroom(c);
    }

    @Override
    public void updateClassroom(Classroom c) {
        classroomRepository.updateClassroom(c);
    }

    @Override
    public void deleteClassroom(Integer id) {
        classroomRepository.deleteClassroom(id);
    }
}
