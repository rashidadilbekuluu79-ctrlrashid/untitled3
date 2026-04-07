package org.example.service.serviceImpl;

import org.example.entity.Lesson;
import org.example.repository.LessonRepository;
import org.example.service.LessonService;

import java.util.List;

public class LessonImpl implements LessonService {
    private final LessonRepository repository = new org.example.repository.repositoryImpl.LessonImpl();
    @Override
    public String saveLesson(Long courseId, Lesson lesson) {
        return repository.saveLesson(courseId, lesson);
    }

    @Override
    public Lesson getByLessonId(Long id) {
        return repository.getByLessonId(id);
    }

    @Override
    public List<Lesson> getAllLesson() {
        return repository.getAllLesson();
    }

    @Override
    public String updateLesson(Long id, Lesson lesson) {
        return repository.updateLesson(id, lesson);
    }

    @Override
    public String deleteLesson(Long id) {
        return repository.deleteLesson(id);
    }
}
