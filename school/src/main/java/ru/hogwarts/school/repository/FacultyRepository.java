package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Faculty;
import java.util.List;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    List<Faculty> findByColorIgnoreCase(String color);  // для фильтрации по цвету
    List<Faculty> findByNameIgnoreCase(String name);  // ← ДОБАВляем фильтрацию по регистру
    List<Faculty> findByNameIgnoreCaseOrColorIgnoreCase(String name, String color);
    //игнор по цвету
}