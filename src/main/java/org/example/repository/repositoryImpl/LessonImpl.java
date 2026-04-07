package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.config.HibernateConfig;
import org.example.entity.Course;
import org.example.entity.Lesson;
import org.example.repository.LessonRepository;

import java.util.List;

public class LessonImpl implements LessonRepository {
    @Override
    public String saveLesson(Long courseId, Lesson lesson) {
        EntityTransaction transaction = null;
        try (EntityManager entityManager = HibernateConfig.getEntityManager()) {
            transaction = entityManager.getTransaction();
            transaction.begin();
            Course course = entityManager.find(Course.class,courseId);
            if (course == null) throw new RuntimeException("Не найден курс по "+courseId);
            lesson.setCourse(course);
            entityManager.persist(lesson);
            transaction.commit();
            return "Успешно добавлено";
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public Lesson getByLessonId(Long id) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.find(Lesson.class,id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Lesson> getAllLesson() {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
           return entityManager.createQuery("SELECT l FROM Lesson l",Lesson.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String updateLesson(Long id, Lesson lesson) {
        EntityTransaction transaction = null;
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            transaction = entityManager.getTransaction();
            transaction.begin();
            Lesson lesson1 = entityManager.find(Lesson.class, id);
            if (lesson1 == null) throw new RuntimeException("Не найден урок по "+id);
            lesson1.setPublisherDate(lesson.getPublisherDate());
            lesson1.setDescription(lesson.getDescription());
            transaction.commit();
            return "Успешно обновлено";
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public String deleteLesson(Long id) {
        EntityTransaction transaction = null;
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            transaction = entityManager.getTransaction();
            transaction.begin();
            Lesson lesson = entityManager.find(Lesson.class, id);
            if (lesson == null) throw new RuntimeException("Не найден урок по "+id);
            entityManager.remove(lesson);
            transaction.commit();
            return "Успешно удалено";
        }catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }
}
