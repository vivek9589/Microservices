package com.learn.microservices.enrollment.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/*

Even though enrollment-service doesn't store or know course details,
it safely talks to course-service using Feign to validate the course before enrolling.
That's the microservices power. 🔄
 */



// @FeignClient(name = "courses-service" , url = "http://localhost:8081")

// now using Eureka , which does not need any hardcoded url
@FeignClient(name = "courses-service")
public interface CourseClient {

        @GetMapping("/courses/{id}")
        CourseDTO getCourseById(@PathVariable("id") Long id);

    @GetMapping("/courses/{id}")
    CourseDTO getCourse(@PathVariable("id") Long courseId);
}
