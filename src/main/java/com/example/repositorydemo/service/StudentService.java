package com.example.repositorydemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.repositorydemo.model.*;
import com.example.repositorydemo.repository.StudentRepository;
@Service
public class StudentService {
	@Autowired
	private StudentRepository studentRepository;
	
	public Student save (Student s)
	{
		return studentRepository.save(s);
		
	}
	public List<Student> getAll()
	{
		return studentRepository.findAll();
		
	}
	public Student getByIdS(Long id)
	{
		return studentRepository.findById(id).orElse(null);
		
	}
	public void delete(Long id)
	{
		studentRepository.deleteById(id);
	}

}
