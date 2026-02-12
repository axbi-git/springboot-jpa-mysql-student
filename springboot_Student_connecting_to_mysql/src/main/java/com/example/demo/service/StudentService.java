package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.Repository;

@Service
public class StudentService {
	@Autowired
    private Repository studentRepo;

    public Student getStudent(int roll, String name, int age, String email) {
    	Student st1 = new Student(roll, name, age, email);
        return studentRepo.save(st1);
    }

}
