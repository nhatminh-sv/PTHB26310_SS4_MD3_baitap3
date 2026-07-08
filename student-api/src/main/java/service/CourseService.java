package service;

import dto.CourseCreateRequest;
import dto.CourseResponse;
import dto.CourseUpdateRequest;
import entity.CourseStatus;
import java.util.List;

public interface CourseService {
    List<CourseResponse> getAllCourses();
    CourseResponse getCourseById(Long id);
    void createCourse(CourseCreateRequest request);
    void updateCourse(Long id, CourseUpdateRequest request);
}