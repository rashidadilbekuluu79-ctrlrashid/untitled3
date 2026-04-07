package org.example;

import org.example.config.HibernateConfig;
import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.entity.Lesson;
import org.example.entity.Student;
import org.example.service.CourseService;
import org.example.service.InstructorService;
import org.example.service.LessonService;
import org.example.service.StudentService;
import org.example.service.serviceImpl.CourseImpl;
import org.example.service.serviceImpl.InstructorImpl;
import org.example.service.serviceImpl.LessonImpl;
import org.example.service.serviceImpl.StudentImpl;

import java.time.LocalDate;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
        CourseService courseRepo = new CourseImpl();
        StudentService studentRepo = new StudentImpl();
        InstructorService instructorRepo = new InstructorImpl();
        LessonService lessonRepo = new LessonImpl();


    }
}
