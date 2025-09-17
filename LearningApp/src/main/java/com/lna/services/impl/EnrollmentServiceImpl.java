package com.lna.services.impl;

import com.lna.pojo.Classroom;
import com.lna.pojo.Enrollment;
import com.lna.pojo.User;
import com.lna.repositories.EnrollmentRepository;
import com.lna.repositories.impl.EnrollmentRepositoryImpl;
import com.lna.services.ClassroomService;
import com.lna.services.EnrollmentService;
import com.lna.services.UserService;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepo;

    @Autowired
    private ClassroomService classroomService;

    @Autowired
    private UserService userService;

    @Override
    public Enrollment addEnrollment(Integer classroomId, Integer userId) {
        Classroom c = classroomService.getClassroomById(classroomId);
        User u = userService.getUserById(userId);
        if (c == null || u == null) {
            return null;
        }

        Enrollment e = new Enrollment();
        e.setClassroomId(c);
        e.setStudentId(u);

        return enrollmentRepo.addEnrollment(e);
    }

    @Override
    public List<Enrollment> getEnrollmentsByClassroom(Integer classroomId) {
        return enrollmentRepo.getEnrollmentsByClassroom(classroomId);
    }

    @Override
    public List<Classroom> getClassroomsOfUser(Integer userId) {
        List<Enrollment> enrollments = enrollmentRepo.getEnrollmentsByUser(userId);
        return enrollments.stream()
                .map(Enrollment::getClassroomId) // assuming getClassroomId() trả về Classroom
                .toList();
    }
     @Override
    public Enrollment getEnrollmentByUserAndClassroom(User user, Classroom classroom) {
        return ((EnrollmentRepositoryImpl) enrollmentRepo).findByUserAndClassroom(user, classroom);
    }

    @Override
    public Enrollment createEnrollment(User user, Classroom classroom) {
        Enrollment e = new Enrollment();
        e.setStudentId(user);
        e.setClassroomId(classroom);
        e.setStatus("PENDING");
        e.setEnrolledAt(new Date());
        return enrollmentRepo.addEnrollment(e);
    }
    
}
