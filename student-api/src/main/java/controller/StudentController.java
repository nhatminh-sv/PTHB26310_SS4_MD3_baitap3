package controller;

import dto.ApiResponse;
import dto.StudentRequest;
import dto.StudentResponse;
import service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // POST /api/students - Tạo sinh viên mới
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createStudent(@Valid @RequestBody StudentRequest request) {
        studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Tạo sinh viên thành công", null));
    }

    // GET /api/students/{id} - Lấy sinh viên theo ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentById(@PathVariable Long id) {
        StudentResponse response = studentService.getStudentById(id);
        return ResponseEntity.ok(ApiResponse.success("Lấy sinh viên thành công", response));
    }

    // GET /api/students - Lấy tất cả sinh viên
    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getAllStudents() {
        List<StudentResponse> responses = studentService.getAllStudents();
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách sinh viên thành công", responses));
    }

    // GET /api/students/search?name=... - Tìm kiếm sinh viên theo tên
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> searchStudentsByName(@RequestParam String name) {
        List<StudentResponse> responses = studentService.searchStudentsByName(name);
        return ResponseEntity.ok(ApiResponse.success("Tìm kiếm sinh viên thành công", responses));
    }

    // PUT /api/students/{id} - Cập nhật sinh viên
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request) {
        StudentResponse response = studentService.updateStudent(id, request);
        return ResponseEntity.ok(ApiResponse.success("Cập nhật sinh viên thành công", response));
    }

    // DELETE /api/students/{id} - Xóa sinh viên
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.success("Xóa sinh viên thành công", null));
    }
}