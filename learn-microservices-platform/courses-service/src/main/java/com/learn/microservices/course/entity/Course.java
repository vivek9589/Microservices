package com.learn.microservices.course.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Table
@Data // -> @Getter , @Setter , @ToString
@NoArgsConstructor
@AllArgsConstructor
public class Course
{
    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String description;
    private String instructor;
}
