package com.example.courseenrollment.bean;

import com.example.courseenrollment.model.Course;
import com.example.courseenrollment.model.Student;
import com.example.courseenrollment.model.Enrollment;
import com.example.courseenrollment.service.DataService;

import java.io.Serializable;
import java.util.Date;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;

@SuppressWarnings("unused")
@ManagedBean(name = "registrationBean")
@SessionScoped
public class RegistrationBean implements Serializable {

    private Student student = new Student();
    private Enrollment currentEnrollment;

    @ManagedProperty(value = "#{courseBean}")
    private CourseBean courseBean;

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Enrollment getCurrentEnrollment() {
        return currentEnrollment;
    }

    public void setCurrentEnrollment(Enrollment currentEnrollment) {
        this.currentEnrollment = currentEnrollment;
    }

    public CourseBean getCourseBean() {
        return courseBean;
    }

    public void setCourseBean(CourseBean courseBean) {
        this.courseBean = courseBean;
    }

    public String register() {
        if (courseBean.getSelectedCourse() != null) {
            // Add student to data service
            DataService.addStudent(student);
            
            // Create enrollment with PENDING status
            currentEnrollment = new Enrollment();
            currentEnrollment.setStudent(student);
            currentEnrollment.setCourse(courseBean.getSelectedCourse());
            currentEnrollment.setEnrollmentDate(new Date());
            currentEnrollment.setStatus("PENDING");
            
            return "payment.xhtml?faces-redirect=true";
        }
        return null;
    }

    public String cancel() {
        student = new Student();
        currentEnrollment = null;
        return "courses.xhtml?faces-redirect=true";
    }
}