package ru.hogwarts.school.model;
import java.util.Objects;
import jakarta.persistence.*;  // ← ДОБАВляем новый ныжный нам импорт после внедрения JPA DepIn

@Entity  // ← ДОБАВИТЬ шаг3.2
public class Student {
    @Id  // и тут
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //добавили тут шаг3.2

    private Long id;
    private String name;
    private int age;
    private String additionalSkills;  // Новое поле!
    // ДОБАВляем пустой конструктор аналогично
    public Student() {
    }

    // Конструктор со всеми полями
    public Student(Long id, String name, int age, String additionalSkills) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.additionalSkills = additionalSkills;
    }

    // Геттеры
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getAdditionalSkills() {
        return additionalSkills;
    }

    // Сеттеры
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAdditionalSkills(String additionalSkills) {
        this.additionalSkills = additionalSkills;
    }

    // equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age &&
                Objects.equals(id, student.id) &&
                Objects.equals(name, student.name) &&
                Objects.equals(additionalSkills, student.additionalSkills);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age, additionalSkills);
    }

    // toString
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", additionalSkills='" + additionalSkills + '\'' +
                '}';
    }
}
