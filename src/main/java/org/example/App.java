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
                        System.out.println("--- Создание курса ---");
                        Course c = new Course();
                        c.setTitle(readString("Введите название курса: "));
                        c.setDescription(readString("Введите описание: "));
                        c.setDateOfStart(LocalDate.now());
                        System.out.println(courseService.saveCourse(c));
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
                        Long id = readLong("Введите ID курса для обновления: ");
                        Course newC = new Course();
                        newC.setTitle(readString("Новое название: "));
                        newC.setDescription(readString("Новое описание: "));
                        System.out.println(courseService.updateCourse(id, newC));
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
                        System.out.println("--- Новый инструктор ---");
                        Instructor i = new Instructor();
                        i.setFirstName(readString("Имя: "));
                        i.setLastName(readString("Фамилия: "));
                        i.setEmail(readEmail("Email: "));
                        i.setPhoneNumber(readString("Телефон: "));
                        System.out.println(instructorService.saveInstructor(i));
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
                        Long id = readLong("Введите ID инструктора: ");
                        Instructor i = new Instructor();
                        i.setFirstName(readString("Новое имя: "));
                        i.setLastName(readString("Фамилия: "));
                        i.setEmail(readEmail("Новый Email: "));
                        i.setPhoneNumber(readString("Телефон: "));
                        System.out.println(instructorService.updateInstructor(id, i));
                    }
                    case 12 -> {
                        System.out.print("ID инструктора для Delete: "); Long id = scanner.nextLong();
                        System.out.println(instructorService.deleteInstructor(id));
                    }
                    case 13 -> {
                        Long cid = readLong("ID существующего курса: ");
                        Instructor i = new Instructor();
                        System.out.println("--- Новый инструктор ---");
                        i.setFirstName(readString("Имя нового инструктора: "));
                        i.setLastName(readString("Фамилия: "));
                        i.setEmail(readEmail("Email: "));
                        i.setPhoneNumber(readString("Телефон: "));
                        System.out.println(instructorService.assignInstructorToCourse(i, cid));
                    }
                    case 14 -> {
                        System.out.print("ID инструктора: "); Long id = scanner.nextLong();
                        System.out.println("Курсы инструктора (getCoursesByInstructorId): " + instructorService.getCoursesByInstructorId(id));
                    }

                    // ========== STUDENT METHODS ==========
                    case 15 -> {
                        Student s = new Student();
                        System.out.println("--- Регистрация студента ---");
                        s.setFirstName(readString("Имя: "));
                        s.setLastName(readString("Фамилия: "));
                        s.setEmail(readEmail("Email: "));
                        s.setPhoneNumber(readString("Телефон: "));
                        System.out.println(studentService.saveStudent(s));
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
                        Long id = readLong("ID студента для Update: ");
                        Student s = new Student();
                        s.setFirstName(readString("Новое имя: "));
                        s.setLastName(readString("Фамилия: "));
                        s.setEmail(readEmail("Новый Email: "));
                        s.setPhoneNumber(readString("Телефон: "));
                        System.out.println(studentService.updateStudent(id, s));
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
                        Lesson l = new Lesson();
                        System.out.println("--- Назначение инструктора ---");
                        Long cid = readLong("ID курса для добавления урока: ");
                        l.setTitle(readString("Название урока: "));
                        l.setDescription(readString("Описание: "));
                        l.setPublisherDate(LocalDate.now());
                        System.out.println(lessonService.saveLesson(cid, l));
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
                        Long lid = readLong("ID урока: ");
                        Lesson l = new Lesson();
                        l.setTitle(readString("Новое название: "));
                        l.setDescription(readString("Описание: "));
                        System.out.println(lessonService.updateLesson(lid, l));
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
    private static String readString(String message) {
        System.out.print(message);
        String res = scanner.nextLine();
        if (res.trim().isEmpty()) throw new RuntimeException("Поле не может быть пустым!");
        return res;
    }

    private static Long readLong(String message) {
        System.out.print(message);
        try {
            return Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            throw new RuntimeException("Нужно ввести число (ID)!");
        }
    }

    private static String readEmail(String message) {
        String email = readString(message);
        if (!email.contains("@")) throw new RuntimeException("Некорректный формат Email (отсутствует @)!");
        return email;
    }
}