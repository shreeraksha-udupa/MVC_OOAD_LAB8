package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("student", new Student());
        model.addAttribute("students", service.getAllStudents());

        return "index";
    }

    @PostMapping("/api/students")
    public String addStudent(@ModelAttribute Student student, Model model) {

        if(service.emailExists(student.getEmail())) {
            model.addAttribute("error", "Student is already registered. Duplicate entries are not allowed.");
            model.addAttribute("students", service.getAllStudents());
            return "index";
        }

        service.saveStudent(student);

        return "redirect:/";
    }
}