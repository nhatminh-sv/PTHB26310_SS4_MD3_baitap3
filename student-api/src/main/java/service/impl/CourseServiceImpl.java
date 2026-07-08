package service.impl;

import dto.CourseCreateRequest;
import dto.CourseInstructorResponse;
import dto.CourseResponse;
import dto.CourseUpdateRequest;
import entity.Course;
import entity.Instructor;
import exception.BusinessException;
import repository.CourseRepository;
import repository.InstructorRepository;
import service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Override
    public List<CourseResponse> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CourseResponse getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Không tìm thấy khóa học với ID: " + id));
        return mapToResponse(course);
    }

    @Override
    @Transactional
    public void createCourse(CourseCreateRequest request) {
        // 1. Tìm giảng viên
        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new BusinessException("Không tìm thấy giảng viên với ID: " + request.getInstructorId()));

        // 2. Tạo khóa học mới
        Course course = Course.builder()
                .title(request.getTitle())
                .status(request.getStatus())
                .instructor(instructor)
                .build();

        // 3. Lưu vào DB
        courseRepository.save(course);
    }

    @Override
    @Transactional
    public void updateCourse(Long id, CourseUpdateRequest request) {
        // 1. Tìm khóa học
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Không tìm thấy khóa học với ID: " + id));

        // 2. Tìm giảng viên mới
        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new BusinessException("Không tìm thấy giảng viên với ID: " + request.getInstructorId()));

        // 3. Cập nhật thông tin
        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        // 4. Lưu vào DB
        courseRepository.save(course);
    }

    // Hàm chuyển Entity → DTO
    private CourseResponse mapToResponse(Course course) {
        CourseInstructorResponse instructorResponse = null;

        if (course.getInstructor() != null) {
            instructorResponse = CourseInstructorResponse.builder()
                    .id(course.getInstructor().getId())
                    .name(course.getInstructor().getName())
                    .build();
        }

        return CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .status(course.getStatus())
                .instructor(instructorResponse)
                .build();
    }
}