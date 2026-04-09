package com.fullstack.backend.service;

import com.fullstack.backend.model.Student;
import com.fullstack.backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student save(Student s) {
        return repo.save(s);
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public double calculateBMI(Long id) {
        Student s = getById(id);
        return s.getWeight() / (s.getHeight() * s.getHeight());
    }
}