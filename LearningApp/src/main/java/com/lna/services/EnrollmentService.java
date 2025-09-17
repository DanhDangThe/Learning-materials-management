package com.lna.services;

import com.lna.pojo.Classroom;
import com.lna.pojo.Enrollment;
import com.lna.pojo.User;
import java.util.List;

public interface EnrollmentService {
    Enrollment addEnrollment(Integer classroomId, Integer userId);
    List<Enrollment> getEnrollmentsByClassroom(Integer classroomId);
    List<Classroom> getClassroomsOfUser(Integer userId);
    Enrollment getEnrollmentByUserAndClassroom(User user, Classroom classroom);
    Enrollment createEnrollment(User user, Classroom classroom); //khi thanh toan
}
