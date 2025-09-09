package com.example.controller;


import com.example.Entity.Student;
import com.example.repo.IStudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private IStudentRepo repo;

    @GetMapping("/save")
    public Student saveStudent()
    {
        Student s1= new Student(101,"asd","noida","25441");
        repo.save(s1);
        return s1;
    }
}
