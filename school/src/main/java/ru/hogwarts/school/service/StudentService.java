package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;  // ← ШАГ 4: Добавляем импорт репозитория

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StudentService {

    // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ HashMap на JPA Repository ↓↓↓
    // БЫЛО:
    // private final Map<Long, Student> students = new HashMap<>();
    // private long lastId = 0;

    // СТАНОВИТСЯ:
    private final StudentRepository studentRepository;
    // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ HashMap на JPA Repository ↑↑↑

    // ↓↓↓ ШАГ 4: Добавляем конструктор с Dependency Injection ↓↓↓
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    // ↑↑↑ ШАГ 4: Добавляем конструктор с Dependency Injection ↑↑↑

    // CREATE - создание студента
    public Student createStudent(Student student) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ ручное управление ID на JPA save ↓↓↓
        // БЫЛО:
        // student.setId(++lastId);
        // students.put(lastId, student);
        // return student;

        // СТАНОВИТСЯ:
        return studentRepository.save(student);  // ID генерируется автоматически
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ ручное управление ID на JPA save ↑↑↑
    }

    // READ - получение студента по ID
    public Student getStudentById(Long id) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ get из HashMap на findById ↓↓↓
        // БЫЛО: return students.get(id);

        // СТАНОВИТСЯ:
        return studentRepository.findById(id).orElse(null);
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ get из HashMap на findById ↑↑↑
    }

    // UPDATE - обновление студента
    public Student updateStudent(Long id, Student student) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ containsKey на existsById + save ↓↓↓
        // БЫЛО:
        // if (!students.containsKey(id)) {
        //     return null;
        // }
        // student.setId(id);
        // students.put(id, student);
        // return student;

        // СТАНОВИТСЯ:
        if (studentRepository.existsById(id)) {
            student.setId(id);
            return studentRepository.save(student);
        }
        return null;
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ containsKey на existsById + save ↑↑↑
    }

    // DELETE - удаление студента
    public Student deleteStudent(Long id) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ remove на findById + deleteById ↓↓↓
        // БЫЛО: return students.remove(id);

        // СТАНОВИТСЯ:
        Student student = getStudentById(id);
        if (student != null) {
            studentRepository.deleteById(id);
        }
        return student;
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ remove на findById + deleteById ↑↑↑
    }

    // READ ALL - получение всех студентов
    public List<Student> getAllStudents() {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ Map на List + findAll ↓↓↓
        // БЫЛО: return new HashMap<>(students);

        // СТАНОВИТСЯ:
        return studentRepository.findAll();
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ Map на List + findAll ↑↑↑
    }

    // ФИЛЬТРАЦИЯ ПО ВОЗРАСТУ
    public List<Student> getStudentsByAge(int age) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ stream фильтрацию на метод репозитория ↓↓↓
        // БЫЛО:
        // return students.values().stream()
        //         .filter(student -> student.getAge() == age)
        //         .collect(Collectors.toList());

        // СТАНОВИТСЯ:
        return studentRepository.findByAge(age);
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ stream фильтрацию на метод репозитория ↑↑↑
    }
    //ДОБАВЛЯЕМ МЕТОД ТАКОЙ
    public List<Student> getStudentsByAgeBetween(int minAge, int maxAge) {
        return studentRepository.findByAgeBetween(minAge, maxAge);
    }

}