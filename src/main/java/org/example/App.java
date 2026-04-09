package org.example;

import org.example.config.HibernateConfig;
import org.example.entity.*;
import org.example.service.*;
import org.example.service.serviceImpl.*;

import java.time.LocalDate;
import java.util.Scanner;

public class App {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        CourseService courseService = new CourseImpl();
        StudentService studentService = new StudentImpl();
        InstructorService instructorService = new InstructorImpl();
        LessonService lessonService = new LessonImpl();

        System.out.println(HibernateConfig.getEntityManager());
        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Очистка буфера

            if (choice == 0) break;

            try {
                switch (choice) {
                    // ========== COURSE METHODS ==========
                    case 1 -> {
                        System.out.println("Вызов saveCourse...");
                        System.out.println(courseService.saveCourse(new Course("Java " + System.currentTimeMillis(), LocalDate.now(), "Backend")));
                    }
                    case 2 -> {
                        System.out.print("ID курса: "); Long id = scanner.nextLong();
                        System.out.println("getByCourseId: " + courseService.getByCourseId(id));
                    }
                    case 3 -> {
                        System.out.println("getAllCourse:");
                        courseService.getAllCourse().forEach(System.out::println);
                    }
                    case 4 -> {
                        System.out.print("ID курса для Update: "); Long id = scanner.nextLong();
                        System.out.println(courseService.updateCourse(id, new Course("Updated Title", LocalDate.now(), "Updated Desc")));
                    }
                    case 5 -> {
                        System.out.print("ID курса для Delete: "); Long id = scanner.nextLong();
                        System.out.println(courseService.deleteCourse(id));
                    }
                    case 6 -> {
                        System.out.print("ID курса: "); Long id = scanner.nextLong();
                        System.out.println("Уроки курса (getCourseLesson): " + courseService.getCourseLesson(id));
                    }
                    case 7 -> {
                        System.out.print("ID курса: "); Long id = scanner.nextLong();
                        System.out.println("Студенты курса (getCourseStudent): " + courseService.getCourseStudent(id));
                    }

                    // ========== INSTRUCTOR METHODS ==========
                    case 8 -> {
                        System.out.println("saveInstructor...");
                        System.out.println(instructorService.saveInstructor(new Instructor("Aizat", "Duisheeva", "aizat" + System.currentTimeMillis() + "@test.com", "0777")));
                    }
                    case 9 -> {
                        System.out.print("ID инструктора: "); Long id = scanner.nextLong();
                        System.out.println("getByInstructorId: " + instructorService.getByInstructorId(id));
                    }
                    case 10 -> {
                        System.out.println("getAllInstructor:");
                        instructorService.getAllInstructor().forEach(System.out::println);
                    }
                    case 11 -> {
                        System.out.print("ID инструктора для Update: "); Long id = scanner.nextLong();
                        System.out.println(instructorService.updateInstructor(id, new Instructor("NewName", "NewLast", "new" + System.currentTimeMillis() + "@test.com", "000")));
                    }
                    case 12 -> {
                        System.out.print("ID инструктора для Delete: "); Long id = scanner.nextLong();
                        System.out.println(instructorService.deleteInstructor(id));
                    }
                    case 13 -> {
                        System.out.print("ID курса: "); Long cid = scanner.nextLong();
                        Instructor i = new Instructor("Ainazik", "Toktomamatova", "ainazik" + System.currentTimeMillis() + "@test.com", "0555");
                        System.out.println(instructorService.assignInstructorToCourse(i, cid));
                    }
                    case 14 -> {
                        System.out.print("ID инструктора: "); Long id = scanner.nextLong();
                        System.out.println("Курсы инструктора (getCoursesByInstructorId): " + instructorService.getCoursesByInstructorId(id));
                    }

                    // ========== STUDENT METHODS ==========
                    case 15 -> {
                        System.out.println("saveStudent...");
                        System.out.println(studentService.saveStudent(new Student("Rashid", "Abdullaev", "rashid" + System.currentTimeMillis() + "@test.kg", "0555")));
                    }
                    case 16 -> {
                        System.out.print("ID студента: "); Long id = scanner.nextLong();
                        System.out.println("getByStudentId: " + studentService.getByStudentId(id));
                    }
                    case 17 -> {
                        System.out.println("getAllStudent:");
                        studentService.getAllStudent().forEach(System.out::println);
                    }
                    case 18 -> {
                        System.out.print("ID студента для Update: "); Long id = scanner.nextLong();
                        System.out.println(studentService.updateStudent(id, new Student("Updated", "Student", "upd" + System.currentTimeMillis() + "@test.kg", "111")));
                    }
                    case 19 -> {
                        System.out.print("ID студента для Delete: "); Long id = scanner.nextLong();
                        System.out.println(studentService.deleteStudent(id));
                    }
                    case 20 -> {
                        System.out.print("ID студента: "); Long sid = scanner.nextLong();
                        System.out.print("ID курса: "); Long cid = scanner.nextLong();
                        System.out.println(studentService.assignStudentToCourse(sid, cid));
                    }
                    case 21 -> {
                        System.out.print("ID студента: "); Long id = scanner.nextLong();
                        System.out.println("Курсы студента (getStudentCourse): " + studentService.getStudentCourse(id));
                    }

                    // ========== LESSON METHODS ==========
                    case 22 -> {
                        System.out.print("ID курса: "); Long cid = scanner.nextLong();
                        System.out.println(lessonService.saveLesson(cid, new Lesson(LocalDate.now(), "Hibernate Content")));
                    }
                    case 23 -> {
                        System.out.print("ID урока: "); Long id = scanner.nextLong();
                        System.out.println("getByLessonId: " + lessonService.getByLessonId(id));
                    }
                    case 24 -> {
                        System.out.println("getAllLesson:");
                        lessonService.getAllLesson().forEach(System.out::println);
                    }
                    case 25 -> {
                        System.out.print("ID урока для Update: "); Long id = scanner.nextLong();
                        System.out.println(lessonService.updateLesson(id, new Lesson(LocalDate.now(), "Updated Lesson Content")));
                    }
                    case 26 -> {
                        System.out.print("ID урока для Delete: "); Long id = scanner.nextLong();
                        System.out.println(lessonService.deleteLesson(id));
                    }

                    default -> System.out.println("Неверный ввод!");
                }
            } catch (Exception e) {
                System.err.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== КУРСЫ ===         === ИНСТРУКТОРЫ ===");
        System.out.println("1. Save               8. Save");
        System.out.println("2. Get By ID          9. Get By ID");
        System.out.println("3. Get All            10. Get All");
        System.out.println("4. Update             11. Update");
        System.out.println("5. Delete             12. Delete");
        System.out.println("6. Get Lessons        13. Assign to Course");
        System.out.println("7. Get Students       14. Get Inst. Courses");
        System.out.println("\n=== СТУДЕНТЫ ===      === УРОКИ ===");
        System.out.println("15. Save              22. Save to Course");
        System.out.println("16. Get By ID         23. Get By ID");
        System.out.println("17. Get All           24. Get All");
        System.out.println("18. Update            25. Update");
        System.out.println("19. Delete            26. Delete");
        System.out.println("20. Assign to Course");
        System.out.println("21. Get Stud. Courses");
        System.out.println("0. ВЫХОД");
        System.out.print("Выбор: ");
    }
}