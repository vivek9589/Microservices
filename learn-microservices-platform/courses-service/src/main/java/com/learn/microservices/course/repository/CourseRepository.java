package com.learn.microservices.course.repository;

import com.learn.microservices.course.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Long> {

    // No need to write anything here, spring Data gives us Crud  methods

}
