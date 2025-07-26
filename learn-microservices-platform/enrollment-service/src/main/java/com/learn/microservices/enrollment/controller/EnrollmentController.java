package com.learn.microservices.enrollment.controller;


import com.learn.microservices.enrollment.entity.Enrollment;
import com.learn.microservices.enrollment.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {


    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService)
    {
        this.enrollmentService = enrollmentService;
    }



    @GetMapping
    public ResponseEntity<List<Enrollment>> getAll()
    {
        return ResponseEntity.ok(enrollmentService.getAll());
    }

    @PostMapping
    public ResponseEntity<Enrollment> enroll(@RequestParam Long studentId,
                                             @RequestParam Long courseId)
    {
        Enrollment saved = enrollmentService.enroll(studentId,courseId);
        return ResponseEntity.ok(saved);
    }


}
