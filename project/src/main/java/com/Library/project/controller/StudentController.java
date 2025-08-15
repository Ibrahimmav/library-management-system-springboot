package com.Library.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.Library.project.model.Student;
import com.Library.project.model.User;
import com.Library.project.repository.StudentRepository;
import com.Library.project.repository.UserRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class StudentController {
    
    @Autowired
    StudentRepository studentRepository;

    @Autowired
    UserRepository userRepository;


    @GetMapping("/student-registration")
    public String studentRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "form/studentRegistration";
    }
    
    @PostMapping("/student-registration")
    public String postMethodName(@ModelAttribute Student student) {
        studentRepository.save(student);

        User user = new User(student.getStudentEmail(), student.getStudentName(),student.getStudentPassword(), "Student");
        userRepository.save(user);
        return "form/success";
    }
    
}
