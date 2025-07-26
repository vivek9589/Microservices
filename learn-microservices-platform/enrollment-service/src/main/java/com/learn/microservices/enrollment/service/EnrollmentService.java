package com.learn.microservices.enrollment.service;


import com.learn.microservices.course.entity.Course;
import com.learn.microservices.enrollment.client.CourseClient;
import com.learn.microservices.enrollment.client.CourseDTO;
import com.learn.microservices.enrollment.entity.Enrollment;
import com.learn.microservices.enrollment.repository.EnrollmentRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {


    private final EnrollmentRepository repo;
    //private final RestTemplate rest;

    private final CourseClient courseClient;

    @Autowired // it's bydefault
    public EnrollmentService(EnrollmentRepository repo,CourseClient courseClient)
    {
        this.repo = repo;
        this.courseClient = courseClient;

    }

    public Enrollment enroll(Long studentId,Long courseId)
    {


        // 1. Call course-service to check course exists


        /*
             // using ResTemplate interface


        String url = "http://localhost:8081/course/" + courseId;
        ResponseEntity<RemoteCourse> resp = rest.getForEntity(url, RemoteCourse.class);
        if (!resp.getStatusCode().is2xxSuccessful() || resp.getBody() == null) {
            throw new RuntimeException("Course not found: " + courseId);
        }

        */

        // use Feign to get course details
        CourseDTO course = courseClient.getCourse(courseId);
        if(course == null)
        {
            throw new RuntimeException("Course not found" + courseId);
        }

        // save enrollment
        Enrollment e = new Enrollment();
        e.setStudentId(studentId);
        e.setCourseId(courseId);
        e.setEnrollmentDate(LocalDate.now());

        return repo.save(e);


    }


    public List<Enrollment> getAll()
    {
        return repo.findAll();
    }


    // fetch by studentID


    // fetch by courseId


}



// Create a simple DTO to hold the remote Course response:
@Data
class RemoteCourse {
    private Long id;
    private String title;
    private String description;
    private String instructor;
    // getters + setters
}