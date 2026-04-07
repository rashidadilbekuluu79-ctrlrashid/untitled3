package org.example.service.serviceImpl;

import org.example.entity.Course;
import org.example.entity.Student;
import org.example.repository.StudentRepository;
import org.example.service.StudentService;

import java.util.List;

public class StudentImpl implements StudentService {
    private final StudentRepository repository = new org.example.repository.repositoryImpl.StudentImpl();
    @Override
    public String saveStudent(Student student) {
        return repository.saveStudent(student);
    }

    @Override
    public Student getByStudentId(Long id) {
        return repository.getByStudentId(id);
    }

    @Override
    public List<Student> getAllStudent() {
        return repository.getAllStudent();
    }

    @Override
    public String updateStudent(Long id, Student student) {
        return repository.updateStudent(id, student);
    }

    @Override
    public String deleteStudent(Long id) {
        return repository.deleteStudent(id);
    }

    @Override
    public String assignStudentToCourse(Long studentId, Long courseId) {
        return repository.assignStudentToCourse(studentId, courseId);
    }

    @Override
    public List<Course> getStudentCourse(Long studentId) {
        return repository.getStudentCourse(studentId);
    }
}
