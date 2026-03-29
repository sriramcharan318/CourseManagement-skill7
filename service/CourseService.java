package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Course;
import com.klu.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    // ADD COURSE
    public Course addCourse(Course course) {
        return repo.save(course);
    }

    // GET ALL COURSES
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    // UPDATE COURSE
    public Course updateCourse(Long id, Course courseDetails) {

        Course course = repo.findById(id).orElseThrow();

        course.setTitle(courseDetails.getTitle());
        course.setDuration(courseDetails.getDuration());
        course.setFee(courseDetails.getFee());

        return repo.save(course);
    }
}