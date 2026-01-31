package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	StudentService ss;

	@PostMapping("addStudent")
	String addStudent(@RequestBody Student s)
	{
		ss.addStudent(s);
		return "Student added";
	}
	
	@DeleteMapping("deleteStudent/{id}")
	String deleteStudent(@PathVariable int id)
	{
		 ss.deleteStudent(id); 
		return "student deleted";
	}
	
	@DeleteMapping("deleteAllStudents")
	String deleteAllStudents()
	{
		ss.deleteAllStudents();
		return "allTeachersDeleted";
	}
	
	@GetMapping("getStudent/{id}")
	Student getStudent(@PathVariable int id)
	{
		 return ss.getStudent(id);
	}
	
	

}
