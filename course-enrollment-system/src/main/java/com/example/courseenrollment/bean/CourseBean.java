package com.example.courseenrollment.bean;

import com.example.courseenrollment.model.Course;
import com.example.courseenrollment.service.DataService;
import java.io.Serializable;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

@ManagedBean(name = "courseBean")
@SessionScoped
public class CourseBean implements Serializable {

    private List<Course> courses;
    private Course selectedCourse;

    public CourseBean() {
        courses = DataService.getAllCourses();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public Course getSelectedCourse() {
        return selectedCourse;
    }

    public void setSelectedCourse(Course selectedCourse) {
        this.selectedCourse = selectedCourse;
    }

    public String selectCourse() {
        if (selectedCourse != null && selectedCourse.getAvailableSeats() > 0) {
            return "register.xhtml?faces-redirect=true";
        }
        return null;
    }
}