package ru.hogwarts.school.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.service.FacultyService;

import java.util.List;

@RestController
@RequestMapping("/faculty")
public class FacultyController {

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    // CREATE - создание факультета
    @PostMapping
    public Faculty createFaculty(@RequestBody Faculty faculty) {
        return facultyService.createFaculty(faculty);
    }

    // READ - получение факультета по ID
    @GetMapping("/{id}")
    public ResponseEntity<Faculty> getFaculty(@PathVariable Long id) {
        Faculty faculty = facultyService.getFacultyById(id);
        if (faculty == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(faculty);
    }

    // UPDATE - обновление факультета
    @PutMapping("/{id}")
    public ResponseEntity<Faculty> updateFaculty(@PathVariable Long id, @RequestBody Faculty faculty) {
        Faculty updatedFaculty = facultyService.updateFaculty(id, faculty);
        if (updatedFaculty == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedFaculty);
    }

    // DELETE - удаление факультета
    @DeleteMapping("/{id}")
    public ResponseEntity<Faculty> deleteFaculty(@PathVariable Long id) {
        Faculty deletedFaculty = facultyService.deleteFaculty(id);
        if (deletedFaculty == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deletedFaculty);
    }

    // READ ALL - получение всех факультетов
    @GetMapping
    // ↓↓↓ ШАГ 5: ФИКСИМ КОНТРОЛЛЕРЫ - МЕНЯЕМ Map на List ↓↓↓
    // БЫЛО (ОШИБКА!):
    // public Map<Long, Faculty> getAllFaculties() {
    //     return facultyService.getAllFaculties();
    // }

    // СТАНОВИТСЯ:
    public List<Faculty> getAllFaculties() {
        return facultyService.getAllFaculties();
    }
    // ↑↑↑ ШАГ 5: ФИКСИМ КОНТРОЛЛЕРЫ - МЕНЯЕМ Map на List ↑↑↑

    // ФИЛЬТРАЦИЯ ФАКУЛЬТЕТОВ ПО ЦВЕТУ
    @GetMapping("/by-color")
    public List<Faculty> getFacultiesByColor(@RequestParam String color) {
        return facultyService.getFacultiesByColor(color);
    }
    //добавляем эндпойнт
    @GetMapping("/by-color-or-name")
    public List<Faculty> getFacultiesByColorOrName(@RequestParam String colorOrName) {
        return facultyService.getFacultiesByColorOrName(colorOrName);
    }

}