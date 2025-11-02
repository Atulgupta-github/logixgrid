package com.example.logixgrid.demo.logixgrid.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.logixgrid.demo.logixgrid.dto.StudentDTO;
import com.example.logixgrid.demo.logixgrid.entity.Course;
import com.example.logixgrid.demo.logixgrid.entity.Student;
import com.example.logixgrid.demo.logixgrid.repository.CourseReposeitory;
import com.example.logixgrid.demo.logixgrid.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repo;
	
	@Autowired
	private CourseReposeitory courseRepo;
	
	public StudentDTO createStudent(StudentDTO dto) {
		
		Student st = new Student();
		st.setName(dto.getName());
		st.setAge(dto.getAge());
		st.setCourses(dto.getCourses());
		
		Student std=	repo.save(st);
		dto.setRollNo(std.getRollNo());
		return dto;
	}

	public Course createCourse(Course course) {
		Course c = courseRepo.save(course);
		return c;
	}

}
