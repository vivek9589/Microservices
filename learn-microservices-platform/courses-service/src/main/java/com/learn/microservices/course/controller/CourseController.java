package com.learn.microservices.course.controller;


import com.learn.microservices.course.entity.Course;
import com.learn.microservices.course.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    // this is field injection , why we not using it , instead we using constructor injection

    /*
    @Autowired
    private CourseService courseService;

    */


    // constructor injection
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }


    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id)
    {
        return courseService.getCourseById(id);
    }


    @PostMapping
    public Course createCourse(@RequestBody Course course)
    {
        return courseService.createCourse(course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id)
    {
        courseService.deleteCourse(id);
    }

}