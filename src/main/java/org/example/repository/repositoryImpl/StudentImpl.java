package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.config.HibernateConfig;
import org.example.entity.Course;
import org.example.entity.Student;
import org.example.repository.StudentRepository;

import java.util.List;

public class StudentImpl implements StudentRepository {
    @Override
    public String saveStudent(Student student) {
        EntityTransaction transaction = null;
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            transaction = entityManager.getTransaction();
            transaction.begin();
            entityManager.persist(student);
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
    public Student getByStudentId(Long id) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.find(Student.class,id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Student> getAllStudent() {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.createQuery("SELECT s FROM Student s",Student.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String updateStudent(Long id, Student student) {
        EntityTransaction transaction =null;
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            transaction = entityManager.getTransaction();
            transaction.begin();
            Student student1 = entityManager.find(Student.class, id);
            if (student1 == null) throw new RuntimeException("Не найдено студент по Id "+id);
            student1.setFirstName(student.getFirstName());
            student1.setLastName(student.getLastName());
            student1.setEmail(student.getEmail());
            student1.setPhoneNumber(student.getPhoneNumber());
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
    public String deleteStudent(Long id) {
        EntityTransaction transaction = null;
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            transaction = entityManager.getTransaction();
            transaction.begin();
            Student student = entityManager.find(Student.class, id);
            if (student == null) throw new RuntimeException("Не найдено студент по Id "+id);
            entityManager.remove(student);
            transaction.commit();
            return "Успешно удалено";
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public String assignStudentToCourse(Long studentId, Long courseId) {
        EntityTransaction transaction = null;
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            transaction = entityManager.getTransaction();
            transaction.begin();
            Student student = entityManager.createQuery(
                            "select s from Student s left join fetch s.courses where s.id = :id", Student.class)
                    .setParameter("id", studentId).getSingleResult();
            Course course = entityManager.createQuery(
                            "select c from Course c left join fetch c.students where c.id = :id", Course.class)
                    .setParameter("id", courseId).getSingleResult();
            if (student == null || course == null) throw new RuntimeException("Не найдено студент или курс по Id ");
            student.getCourses().add(course);
            course.getStudents().add(student);
            transaction.commit();
            return "Успешно устоновлен связ";
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Course> getStudentCourse(Long studentId) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.createQuery("SELECT c FROM Student s JOIN s.courses c WHERE s.id=:id",Course.class)
                    .setParameter("id",studentId)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
