package com.learn.microservices.enrollment.repository;

import com.learn.microservices.enrollment.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {

    // Optional: findByStudentId, findByCourseId methods later

}
