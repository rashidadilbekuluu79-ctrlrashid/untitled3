package org.example.service;

import org.example.entity.Lesson;

import java.util.List;

public interface LessonService {
    String saveLesson(Long courseId, Lesson lesson);

    Lesson getByLessonId(Long id);

    List<Lesson> getAllLesson();

    String updateLesson(Long id,Lesson lesson);

    String deleteLesson(Long id);
}
