package com.example.repositorydemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.repositorydemo.model.Student;
//Student class of Long type
@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

}
