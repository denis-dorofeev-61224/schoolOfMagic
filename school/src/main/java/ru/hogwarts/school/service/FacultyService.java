package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.repository.FacultyRepository;  // ← ШАГ 4: Добавляем импорт репозитория

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FacultyService {

    // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ HashMap на JPA Repository ↓↓↓
    // БЫЛО:
    // private final Map<Long, Faculty> faculties = new HashMap<>();
    // private long lastId = 0;

    // СТАНОВИТСЯ:
    private final FacultyRepository facultyRepository;
    // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ HashMap на JPA Repository ↑↑↑

    // ↓↓↓ ШАГ 4: Добавляем конструктор с Dependency Injection ↓↓↓
    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }
    // ↑↑↑ ШАГ 4: Добавляем конструктор с Dependency Injection ↑↑↑

    // CREATE - создание факультета
    public Faculty createFaculty(Faculty faculty) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ ручное управление ID на JPA save ↓↓↓
        // БЫЛО:
        // faculty.setId(++lastId);
        // faculties.put(lastId, faculty);
        // return faculty;

        // СТАНОВИТСЯ:
        return facultyRepository.save(faculty);  // ID генерируется автоматически
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ ручное управление ID на JPA save ↑↑↑
    }

    // READ - получение факультета по ID
    public Faculty getFacultyById(Long id) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ get из HashMap на findById ↓↓↓
        // БЫЛО: return faculties.get(id);

        // СТАНОВИТСЯ:
        return facultyRepository.findById(id).orElse(null);
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ get из HashMap на findById ↑↑↑
    }

    // UPDATE - обновление факультета
    public Faculty updateFaculty(Long id, Faculty faculty) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ containsKey на existsById + save ↓↓↓
        // БЫЛО:
        // if (!faculties.containsKey(id)) {
        //     return null;
        // }
        // faculty.setId(id);
        // faculties.put(id, faculty);
        // return faculty;

        // СТАНОВИТСЯ:
        if (facultyRepository.existsById(id)) {
            faculty.setId(id);
            return facultyRepository.save(faculty);
        }
        return null;
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ containsKey на existsById + save ↑↑↑
    }

    // DELETE - удаление факультета
    public Faculty deleteFaculty(Long id) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ remove на findById + deleteById ↓↓↓
        // БЫЛО: return faculties.remove(id);

        // СТАНОВИТСЯ:
        Faculty faculty = getFacultyById(id);
        if (faculty != null) {
            facultyRepository.deleteById(id);
        }
        return faculty;
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ remove на findById + deleteById ↑↑↑
    }

    // READ ALL - получение всех факультетов
    public List<Faculty> getAllFaculties() {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ Map на List + findAll ↓↓↓
        // БЫЛО: return new HashMap<>(faculties);

        // СТАНОВИТСЯ:
        return facultyRepository.findAll();
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ Map на List + findAll ↑↑↑
    }

    // ФИЛЬТРАЦИЯ ПО ЦВЕТУ
    public List<Faculty> getFacultiesByColor(String color) {
        // ↓↓↓ ШАГ 4: ЗАМЕНЯЕМ stream фильтрацию на метод репозитория ↓↓↓
        // БЫЛО:
        // return faculties.values().stream()
        //         .filter(faculty -> faculty.getColor().equalsIgnoreCase(color))
        //         .collect(Collectors.toList());

        // СТАНОВИТСЯ:
        return facultyRepository.findByColorIgnoreCase(color);
        // ↑↑↑ ШАГ 4: ЗАМЕНЯЕМ stream фильтрацию на метод репозитория ↑↑↑
    }
    // ДОбавляем метод
    public List<Faculty> getFacultiesByColorOrName(String colorOrName) {
        return facultyRepository.findByNameIgnoreCaseOrColorIgnoreCase(colorOrName, colorOrName);
    }

}