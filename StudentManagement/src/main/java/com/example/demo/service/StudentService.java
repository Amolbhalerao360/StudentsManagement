package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;

@Service
public class StudentService {
	
	@Autowired
	StudentRepo sr;
	
	public void addStudent(Student s)
	{
		sr.save(s);
		
	}

	public void deleteStudent(int id)
	{
		sr.deleteById(id);
	}
	
	public Student getStudent(int id)
	{ 
		return sr.findById(id).get();
	}
	
	public void deleteAllStudents()
	{
		sr.deleteAll();
	}
}
