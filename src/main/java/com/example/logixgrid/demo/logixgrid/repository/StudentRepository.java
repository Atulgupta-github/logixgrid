package com.example.logixgrid.demo.logixgrid.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.logixgrid.demo.logixgrid.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}
