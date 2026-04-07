package org.example.service.serviceImpl;

import org.example.entity.Course;
import org.example.entity.Lesson;
import org.example.entity.Student;
import org.example.repository.CourseRepository;
import org.example.service.CourseService;

import java.util.List;

public class CourseImpl implements CourseService {
    private final CourseRepository courseRepository = new org.example.repository.repositoryImpl.CourseImpl();
    @Override
    public String saveCourse(Course course) {
        return courseRepository.saveCourse(course);
    }

    @Override
    public Course getByCourseId(Long id) {
        return courseRepository.getByCourseId(id);
    }

    @Override
    public List<Course> getAllCourse() {
        return courseRepository.getAllCourse();
    }

    @Override
    public String updateCourse(Long id, Course newCourse) {
        return courseRepository.updateCourse(id,newCourse);
    }

    @Override
    public String deleteCourse(Long id) {
        return courseRepository.deleteCourse(id);
    }

    @Override
    public List<Lesson> getCourseLesson(Long courseId) {
        return courseRepository.getCourseLesson(courseId);
    }

    @Override
    public List<Student> getCourseStudent(Long courseId) {
        return courseRepository.getCourseStudent(courseId);
    }
}
