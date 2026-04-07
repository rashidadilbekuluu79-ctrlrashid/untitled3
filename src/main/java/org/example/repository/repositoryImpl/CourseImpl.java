package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Course;
import org.example.entity.Lesson;
import org.example.entity.Student;
import org.example.repository.CourseRepository;

import java.util.List;

public class CourseImpl implements CourseRepository {
    @Override
    public String saveCourse(Course course) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(course);
            entityManager.getTransaction().commit();
            return "Успешно добавлено";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw new RuntimeException(e);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public Course getByCourseId(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Course course = entityManager.find(Course.class, id);
            if (course == null) throw new RuntimeException("Не найдено курс по Id "+id);
            entityManager.getTransaction().commit();
            return course;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<Course> getAllCourse() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            return entityManager.createQuery("SELECT DISTINCT c FROM Course c LEFT JOIN FETCH c.lessons", Course.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String updateCourse(Long id, Course newCourse) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Course course = entityManager.find(Course.class, id);
            if (course == null) throw new RuntimeException("Не найдено курс по Id "+id);
            course.setTitle(newCourse.getTitle());
            course.setDateOfStart(newCourse.getDateOfStart());
            course.setDescription(newCourse.getDescription());
            entityManager.getTransaction().commit();
            return "Успешно обновлено";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String deleteCourse(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Course course = entityManager.find(Course.class, id);
            if (course == null) throw new RuntimeException("Не найдено курс по Id "+id);
            entityManager.remove(course);
            entityManager.getTransaction().commit();
            return "Успешно удалено";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<Lesson> getCourseLesson(Long courseId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            return entityManager.createQuery("SELECT DISTINCT l FROM Course c JOIN c.lessons l WHERE c.id=:id", Lesson.class)
                     .setParameter("id",courseId)
                     .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<Student> getCourseStudent(Long courseId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            return entityManager.createQuery("SELECT s FROM Course c JOIN c.students s WHERE c.id=:id",Student.class)
                    .setParameter("id",courseId)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }
}
