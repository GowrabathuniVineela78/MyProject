package com.example.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.repositorydemo.model.Student;
import com.example.repositorydemo.repository.StudentRepository;

@Component
public class DataLoader implements CommandLineRunner{
	private final StudentRepository studentRepository;
	
	
	public DataLoader(StudentRepository studentRepository)
	{
		this.studentRepository=studentRepository;
	}
		@Override
		public void run(String... args) throws Exception
		{
			//clear table first
			

		//Insert 4 students
			 studentRepository.save(new Student("Alice", "alice@example.com"));
		        Thread.sleep(3000); // wait 3 seconds before next insert

		        studentRepository.save(new Student("Bob", "bob@example.com"));
		        Thread.sleep(3000);

		        studentRepository.save(new Student("Charlie", "charlie@example.com"));
		        Thread.sleep(3000);

		        studentRepository.save(new Student("David", "david@example.com"));
		        Thread.sleep(3000);

		        System.out.println("✅ 4 Students inserted successfully!");
	}

}
