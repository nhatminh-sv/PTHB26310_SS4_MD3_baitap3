package repository;

import entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Kiểm tra mã sinh viên đã tồn tại chưa
    boolean existsByStudentCode(String studentCode);

    // Tìm sinh viên theo mã
    Optional<Student> findByStudentCode(String studentCode);

    // Tìm kiếm sinh viên theo tên (không phân biệt hoa thường)
    List<Student> findByNameContainingIgnoreCase(String name);
}