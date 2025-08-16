package com.example.repositorydemo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.repositorydemo.model.Student;
import com.example.repositorydemo.repository.StudentRepository;
import com.example.repositorydemo.service.StudentService;
@RestController
@RequestMapping("/students")
// table name
public class StudentController
{
	private final StudentRepository
	repository;
	public StudentController(StudentRepository repository)
	{
		this.repository=repository;
	}
	//Insert Student
	@PostMapping
	public Student createStudent(@RequestBody Student student)
	{
		return repository.save(student);
		
	}
	//Fetch all Students
	@GetMapping
	public List<Student> getAllStudents()
	{
		return repository.findAll();
	}
	//Delete student by ID
	@DeleteMapping("/{id}")
	public String deleteString(@PathVariable Long id)
	{
		repository.deleteById(id);
		return "Deleted student with id: "+id;
	}
	
}
