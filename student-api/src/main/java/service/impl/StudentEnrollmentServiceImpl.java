package service.impl;

import entity.Course;
import entity.Student;
import entity.StudentEnrollment;
import exception.BusinessException;
import repository.CourseRepository;
import repository.StudentEnrollmentRepository;
import repository.StudentRepository;
import service.StudentEnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentEnrollmentServiceImpl implements StudentEnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository studentEnrollmentRepository;

    @Override
    @Transactional
    public void enrollStudent(Long studentId, Long courseId) {
        // 1. Tìm Student
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new BusinessException("Không tìm thấy sinh viên với ID: " + studentId));

        // 2. Tìm Course
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new BusinessException("Không tìm thấy khóa học với ID: " + courseId));

        // 3. Tạo StudentEnrollment
        StudentEnrollment enrollment = StudentEnrollment.builder()
                .student(student)
                .course(course)
                .build();

        // 4. Lưu vào DB
        studentEnrollmentRepository.save(enrollment);
    }
}