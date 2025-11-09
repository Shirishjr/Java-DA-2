package com.example.courseenrollment.service;

import com.example.courseenrollment.model.Course;
import com.example.courseenrollment.model.Student;
import com.example.courseenrollment.model.Enrollment;
import com.example.courseenrollment.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.*;

public class DataService {

    static {
        // Initialize sample data on startup
        initializeSampleData();
    }

    private static void initializeSampleData() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // Create sample courses
            Course course1 = new Course(null, "Java Programming",
                    "Complete Java course from basics to advanced",
                    "Dr. Smith", new Date(), 299.99, 30);

            Course course2 = new Course(null, "Web Development",
                    "HTML, CSS, JavaScript and modern frameworks",
                    "Prof. Johnson", new Date(), 349.99, 25);

            Course course3 = new Course(null, "Database Design",
                    "SQL, NoSQL and database optimization",
                    "Dr. Williams", new Date(), 279.99, 20);

            Course course4 = new Course(null, "Python for Data Science",
                    "Python programming with data analysis libraries",
                    "Dr. Brown", new Date(), 399.99, 15);

            session.save(course1);
            session.save(course2);
            session.save(course3);
            session.save(course4);

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // -------------------- Course Methods --------------------
    public static void addCourse(Course course) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(course);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static List<Course> getAllCourses() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Course> query = session.createQuery("FROM Course", Course.class);
            return query.list();
        } finally {
            session.close();
        }
    }

    public static Course getCourseById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Course.class, id);
        } finally {
            session.close();
        }
    }

    public static void updateCourse(Course course) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(course);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // -------------------- Student Methods --------------------
    public static void addStudent(Student student) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(student);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static Student getStudentByEmail(String email) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Student> query = session.createQuery(
                "FROM Student WHERE email = :email", Student.class);
            query.setParameter("email", email);
            return query.uniqueResult();
        } finally {
            session.close();
        }
    }

    // -------------------- Enrollment Methods --------------------
    public static void addEnrollment(Enrollment enrollment) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            
            // Use merge to handle detached entities
            Student student = (Student) session.merge(enrollment.getStudent());
            Course course = (Course) session.merge(enrollment.getCourse());
            
            enrollment.setStudent(student);
            enrollment.setCourse(course);
            
            session.save(enrollment);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static List<Enrollment> getEnrollmentsByStudent(int studentId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Enrollment> query = session.createQuery(
                "FROM Enrollment e WHERE e.student.id = :studentId", Enrollment.class);
            query.setParameter("studentId", studentId);
            return query.list();
        } finally {
            session.close();
        }
    }

    public static Enrollment getEnrollmentById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Enrollment.class, id);
        } finally {
            session.close();
        }
    }
}