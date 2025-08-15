package com.Library.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.Library.project.model.Admin;
import com.Library.project.model.User;
import com.Library.project.repository.AdminRepository;
import com.Library.project.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class adminController {
    
    @Autowired 
    AdminRepository adminRepository;

    @Autowired
    UserRepository userRepository;

    @GetMapping("/admin-registration")
    public String AdminRegistrationForm(Model model) {
        model.addAttribute("admin", new Admin());
        return "form/adminRegistration";
    }
    
    @PostMapping("/admin-registration")
    public String postMethodName(@ModelAttribute Admin admin) {

        adminRepository.save(admin);

        User user = new User(admin.getAdminEmail(),admin.getAdminName(), admin.getAdminPassword(),"Admin");

        userRepository.save(user);
        return "form/success";
    }
    
}
