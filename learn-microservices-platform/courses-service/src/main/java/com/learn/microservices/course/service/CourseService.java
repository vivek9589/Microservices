package com.learn.microservices.course.service;


import com.learn.microservices.course.entity.Course;
import com.learn.microservices.course.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {


    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository)
    {
        this.courseRepository = courseRepository;
    }


    // write down the method like get,delete,post ,put etc.
    // written in the service layer.

    // get method

    public List<Course> getAllCourses()
    {
        return courseRepository.findAll();
    }

    // method :- getById

    public Course getCourseById(Long id)
    {
        return courseRepository.findById(id).orElse(null);
    }

    // create method

    public Course createCourse(Course course)
    {
        return courseRepository.save(course);
    }


    // delete course method


    public void deleteCourse(Long id)
    {
        courseRepository.deleteById(id);
    }



}
