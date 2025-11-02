package com.example.logixgrid.demo.logixgrid.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.logixgrid.demo.logixgrid.entity.Course;

public interface CourseReposeitory extends JpaRepository<Course, Integer> {

}
