package sboot.Student;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {
List<Student> findByNameContainingIgnoreCase(String name);
@Query("SELECT s FROM Student s WHERE s.id=:id")
List<Student> findByStudentId(@Param("id") Long id);
}
