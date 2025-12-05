package ru.hogwarts.school.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE - создание студента
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    // READ - получение студента по ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    // UPDATE - обновление студента
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Student updatedStudent = studentService.updateStudent(id, student);
        if (updatedStudent == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedStudent);
    }

    // DELETE - удаление студента
    @DeleteMapping("/{id}")
    public ResponseEntity<Student> deleteStudent(@PathVariable Long id) {
        Student deletedStudent = studentService.deleteStudent(id);
        if (deletedStudent == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deletedStudent);
    }

    // READ ALL - получение всех студентов
    @GetMapping
    // ↓↓↓ ШАГ 5: ФИКСИМ КОНТРОЛЛЕРЫ - МЕНЯЕМ Map на List ↓↓↓
    // БЫЛО (ОШИБКА!):
    // public Map<Long, Student> getAllStudents() {
    //     return studentService.getAllStudents();
    // }

    // СТАНОВИТСЯ:
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
    // ↑↑↑ ШАГ 5: ФИКСИМ КОНТРОЛЛЕРЫ - МЕНЯЕМ Map на List ↑↑↑

    // ФИЛЬТРАЦИЯ СТУДЕНТОВ ПО ВОЗРАСТУ
    @GetMapping("/by-age")
    public List<Student> getStudentsByAge(@RequestParam int age) {
        return studentService.getStudentsByAge(age);
    }
    //ДОБАВЛЯЕМ ЭНДПОЙНТ
    @GetMapping("/by-age-between")
    public List<Student> getStudentsByAgeBetween(@RequestParam int min, @RequestParam int max) {
        return studentService.getStudentsByAgeBetween(min, max);
    }
    //добавляем эндпойнты для связи
    @GetMapping("/{id}/faculty")
    public ResponseEntity<Faculty> getFacultyByStudent(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student.getFaculty());
    }
}