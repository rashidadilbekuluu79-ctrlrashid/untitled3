package org.example.repository;

import org.example.entity.Lesson;

import java.util.List;

public interface LessonRepository {

    String saveLesson(Long courseId,Lesson lesson);

    Lesson getByLessonId(Long id);

    List<Lesson> getAllLesson();

    String updateLesson(Long id,Lesson lesson);

    String deleteLesson(Long id);

}
