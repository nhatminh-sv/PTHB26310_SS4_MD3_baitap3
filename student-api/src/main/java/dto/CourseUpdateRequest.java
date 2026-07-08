package dto;

import entity.CourseStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CourseUpdateRequest {

    @NotBlank(message = "Title không được để trống")
    private String title;

    @NotNull(message = "Status không được để trống")
    private CourseStatus status;

    @NotNull(message = "Instructor ID không được để trống")
    private Long instructorId;
}
