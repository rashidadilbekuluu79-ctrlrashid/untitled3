package org.example.service;

import org.example.entity.Course;
import org.example.entity.Instructor;

import java.util.List;

public interface InstructorService {
    String saveInstructor(Instructor instructor);

    Instructor getByInstructorId(Long id);

    List<Instructor> getAllInstructor();

    String updateInstructor(Long id, Instructor instructor);

    String deleteInstructor(Long id);

    String assignInstructorToCourse(Instructor instructor, Long courseId);

    List<Course> getCoursesByInstructorId(Long instructorId);
}
