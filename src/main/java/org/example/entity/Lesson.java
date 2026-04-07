package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_lesson")
    @SequenceGenerator(name = "gen_lesson",sequenceName = "seq_lesson",allocationSize = 1)
    private Long id;

    @Column
    private String title;

    @Column(name = "publisher_date")
    private LocalDate publisherDate;

    @Column
    private String description;

    @ManyToOne
    @ToString.Exclude
    private Course course;

    public Lesson(LocalDate publisherDate, String description) {
        this.publisherDate = publisherDate;
        this.description = description;
    }

    public Lesson(LocalDate publisherDate, String description, Course course) {
        this.publisherDate = publisherDate;
        this.description = description;
        this.course = course;
    }
}
