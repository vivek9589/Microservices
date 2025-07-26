package com.learn.microservices.enrollment.client;


import lombok.Data;

@Data
public class CourseDTO {

    private Long id;
    private String title;
    private String description;
    private String instructor;

}
