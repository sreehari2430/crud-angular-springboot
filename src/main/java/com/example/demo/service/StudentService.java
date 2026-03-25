package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.StudentRepository;
import com.example.demo.model.Student;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public List<Student> getAll(){
        return repo.findAll();
    }

    public Student save(
        Student s
    ) {
        return repo.save(s);
    }

    public void delete(
        Long id
    ) {
        repo.deleteById(id);
    }
}
