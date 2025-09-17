package com.lna.repositories;

import com.lna.pojo.Classroom;
import com.lna.pojo.Enrollment;
import com.lna.pojo.User;
import java.util.List;

public interface EnrollmentRepository {
    Enrollment addEnrollment(Enrollment e);
    List<Enrollment> getEnrollmentsByClassroom(Integer classroomId);
    List<Enrollment> getEnrollmentsByUser(Integer userId);
    Enrollment findByUserAndClassroom(User user, Classroom classroom);
}
