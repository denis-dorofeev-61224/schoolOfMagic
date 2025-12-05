package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Student;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByAge(int age);  // для фильтрации по возрасту
    List<Student> findByAgeBetween(int minAge, int maxAge);  // ← ДОБАВляем для фильтрации по возрасту
}