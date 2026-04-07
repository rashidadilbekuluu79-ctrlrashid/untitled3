package org.example.service;

import org.example.entity.Course;
import org.example.entity.Student;

import java.util.List;

public interface StudentService {
    String saveStudent(Student student);

    Student getByStudentId(Long id);

    List<Student> getAllStudent();

    String updateStudent(Long id,Student student);

    String deleteStudent(Long id);

    String assignStudentToCourse(Long studentId,Long courseId);

    List<Course> getStudentCourse(Long studentId);
}
