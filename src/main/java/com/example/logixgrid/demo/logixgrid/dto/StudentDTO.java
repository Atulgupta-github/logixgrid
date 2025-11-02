package com.example.logixgrid.demo.logixgrid.dto;

import java.util.List;

import com.example.logixgrid.demo.logixgrid.entity.Course;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {

    private int rollNo;
    private String name;
    private String address;  // lowercase
    private int age;
    private List<Course> courses;  // fixed typo
}
