package dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StudentEnrollmentRequest {

    @NotNull(message = "Student ID không được để trống")
    private Long studentId;

    @NotNull(message = "Course ID không được để trống")
    private Long courseId;
}