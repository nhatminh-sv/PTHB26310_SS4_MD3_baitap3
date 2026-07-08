package service.impl;

import dto.InstructorCreateRequest;
import entity.Instructor;
import repository.InstructorRepository;
import service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepository;

    @Override
    @Transactional
    public void createInstructor(InstructorCreateRequest request) {
        // Tạo đối tượng Instructor từ request (không cần ID)
        Instructor instructor = Instructor.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();

        // JPA tự động hiểu: không có ID = tạo mới
        instructorRepository.save(instructor);
    }
}