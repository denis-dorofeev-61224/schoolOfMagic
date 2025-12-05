package ru.hogwarts.school.model;
import java.util.Objects;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Faculty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String color;

    // ДОБАВляем  ЭТИ ДВЕ СТРОЧКИ-это нам для связи
    @OneToMany(mappedBy = "faculty")
    private List<Student> students;

    public Faculty() {
    }

    // Конструктор без студентов (для обратной совместимости)
    public Faculty(Long id, String name, String color) {
        this.id = id;
        this.name = name;
        this.color = color;
    }

    // Новый конструктор со студентами (необязательно, но можно добавить для подстраховки)
    public Faculty(Long id, String name, String color, List<Student> students) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.students = students;
    }

    // Геттеры
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getColor() { return color; }
    public List<Student> getStudents() { return students; }  // ДОБАВЬ ЭТОТ ГЕТТЕР

    // Сеттеры
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setColor(String color) { this.color = color; }
    public void setStudents(List<Student> students) { this.students = students; }
    //добавили этот сеттер)))

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Faculty faculty = (Faculty) o;
        return Objects.equals(id, faculty.id) &&
                Objects.equals(name, faculty.name) &&
                Objects.equals(color, faculty.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, color);
    }

    // toString - обновляем
    @Override
    public String toString() {
        return "Faculty{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", studentsCount=" + (students != null ? students.size() : 0) +
                '}';
    }
}