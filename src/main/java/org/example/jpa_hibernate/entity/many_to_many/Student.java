package org.example.jpa_hibernate.entity.many_to_many;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentName;

    @ManyToMany
    @JoinTable(
            name = "student_course", // Имя связующей таблицы
            joinColumns = @JoinColumn(name = "student_id"), // Внешний ключ для Student
            inverseJoinColumns = @JoinColumn(name = "course_id") // Внешний ключ для Course
    )
    private Set<Course> courses = new HashSet<>();
}
