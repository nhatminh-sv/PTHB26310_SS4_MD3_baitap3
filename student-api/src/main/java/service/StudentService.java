package service;

import dto.StudentRequest;
import dto.StudentResponse;
import java.util.List;

public interface StudentService {
    void createStudent(StudentRequest request);  // Đã sửa: trả về void thay vì StudentResponse
    StudentResponse getStudentById(Long id);
    List<StudentResponse> getAllStudents();
    List<StudentResponse> searchStudentsByName(String name);
    StudentResponse updateStudent(Long id, StudentRequest request);
    void deleteStudent(Long id);
}