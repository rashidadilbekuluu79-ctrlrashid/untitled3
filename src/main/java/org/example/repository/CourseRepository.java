package org.example.repository;

import org.example.entity.Course;
import org.example.entity.Lesson;
import org.example.entity.Student;

import java.util.List;

public interface CourseRepository {
    String saveCourse(Course course);

    Course getByCourseId(Long id);

    List<Course> getAllCourse();

    String updateCourse(Long id,Course newCourse);

    String deleteCourse(Long id);

    List<Lesson> getCourseLesson(Long courseId);

    List<Student> getCourseStudent(Long courseId);
}
