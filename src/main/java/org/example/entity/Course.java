package org.example.entity;

import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_course")
    @SequenceGenerator(name = "gen_course", sequenceName = "seq_course", allocationSize = 1)
    private Long id;

    private String title;

    @Column(name = "date_of_start")
    private LocalDate dateOfStart;

    private String description;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Lesson> lessons = new ArrayList<>();

    @ManyToMany(mappedBy = "courses", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH})
    @ToString.Exclude
    private List<Instructor> instructors = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH})
    @JoinTable(
            name = "courses_students",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    @ToString.Exclude
    private List<Student> students = new ArrayList<>();


    public Course(String description, LocalDate dateOfStart, String title) {
        this.description = description;
        this.dateOfStart = dateOfStart;
        this.title = title;
    }

    public Course(String title, LocalDate dateOfStart, String description, List<Lesson> lessons, List<Instructor> instructors, List<Student> students) {
        this.title = title;
        this.dateOfStart = dateOfStart;
        this.description = description;
        this.lessons = lessons;
        this.instructors = instructors;
        this.students = students;
    }

}
