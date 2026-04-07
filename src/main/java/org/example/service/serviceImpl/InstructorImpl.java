package org.example.service.serviceImpl;

import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.repository.InstructorRepository;
import org.example.service.InstructorService;

import java.util.List;

public class InstructorImpl implements InstructorService {
    private final InstructorRepository repository = new org.example.repository.repositoryImpl.InstructorImpl();
    @Override
    public String saveInstructor(Instructor instructor) {
        return repository.saveInstructor(instructor);
    }

    @Override
    public Instructor getByInstructorId(Long id) {
        return repository.getByInstructorId(id);
    }

    @Override
    public List<Instructor> getAllInstructor() {
        return repository.getAllInstructor();
    }

    @Override
    public String updateInstructor(Long id, Instructor instructor) {
        return repository.updateInstructor(id, instructor);
    }

    @Override
    public String deleteInstructor(Long id) {
        return repository.deleteInstructor(id);
    }

    @Override
    public String assignInstructorToCourse(Instructor instructor, Long courseId) {
        return repository.assignInstructorToCourse(instructor, courseId);
    }

    @Override
    public List<Course> getCoursesByInstructorId(Long instructorId) {
        return repository.getCoursesByInstructorId(instructorId);
    }
}
