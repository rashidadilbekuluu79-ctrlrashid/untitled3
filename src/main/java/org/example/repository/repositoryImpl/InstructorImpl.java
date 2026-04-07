package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.config.HibernateConfig;
import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.repository.InstructorRepository;

import java.util.List;

public class InstructorImpl implements InstructorRepository {

    @Override
    public String saveInstructor(Instructor instructor) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.persist(instructor);
            transaction.commit();
            return "Инструктор успешно сохранен";
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            throw new RuntimeException(e.getMessage());
        } finally {
            entityManager.close();
        }
    }

    @Override
    public Instructor getByInstructorId(Long id) {
        // Для чтения можно оставить try-with-resources, это безопасно
        try (EntityManager entityManager = HibernateConfig.getEntityManager()) {
            return entityManager.find(Instructor.class, id);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Instructor> getAllInstructor() {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()) {
            return entityManager.createQuery("SELECT i FROM Instructor i", Instructor.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public String updateInstructor(Long id, Instructor instructor) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            Instructor existing = entityManager.find(Instructor.class, id);
            if (existing == null) throw new RuntimeException("Инструктор не найден");

            existing.setFirstName(instructor.getFirstName());
            existing.setLastName(instructor.getLastName());
            existing.setEmail(instructor.getEmail());
            existing.setPhoneNumber(instructor.getPhoneNumber());

            transaction.commit();
            return "Данные инструктора обновлены";
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            throw new RuntimeException(e.getMessage());
        } finally {
            entityManager.close();
        }
    }

    @Override
    public String deleteInstructor(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            Instructor instructor = entityManager.find(Instructor.class, id);
            if (instructor == null) throw new RuntimeException("Инструктор не найден");

            entityManager.remove(instructor);
            transaction.commit();
            return "Успешно удален";
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            throw new RuntimeException(e.getMessage());
        } finally {
            entityManager.close();
        }
    }

    @Override
    public String assignInstructorToCourse(Instructor instructor, Long courseId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            Course course = entityManager.find(Course.class, courseId);
            if (course == null) throw new RuntimeException("Курс с ID " + courseId + " не найден");
            Instructor managedInstructor = entityManager.merge(instructor);
            managedInstructor.getCourses().add(course);
            course.getInstructors().add(managedInstructor);

            transaction.commit();
            return "успешно добавлено и привязан к курсу";
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            throw new RuntimeException(e.getMessage());
        } finally {
            entityManager.close();
        }
    }

    @Override
    public List<Course> getCoursesByInstructorId(Long instructorId) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()) {
            return entityManager.createQuery(
                            "SELECT c FROM Course c JOIN c.instructors i WHERE i.id = :id", Course.class)
                    .setParameter("id", instructorId)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при получении курсов: " + e.getMessage());
        }
    }
}