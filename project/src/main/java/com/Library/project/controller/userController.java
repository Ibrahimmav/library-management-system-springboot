package com.Library.project.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.Library.project.model.User;
import com.Library.project.repository.*;
import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;



@Controller
public class userController {

    @Autowired 
    UserRepository userRepository;

    private String role;
    
    private long Userid;


    public long getUserid() {
        return Userid;
    }

    public void setUserid(long userid) {
        Userid = userid;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @GetMapping("login")
    public String loginForm(Model model) {

        return "form/login";
    }

    @PostMapping("login")
    public String loginString(@RequestParam String UserEmail, @RequestParam String UserPassword, Model model, HttpSession session) {

        User user = userRepository.findByMailId(UserEmail);

        if(user != null && UserPassword.equals(user.getPassword())){
            session.setAttribute("loggedInUser", user);
            session.setAttribute("loggedInUserEmail", user.getMailId());
            session.setAttribute("loggedInUserName", user.getUserName());
            session.setAttribute("loggedInUserRole", user.getRole());
            model.addAttribute("userName", user.getUserName());
            this.Userid = user.getId();
        }else{
            model.addAttribute("failed", "user id or password is incorrect");
            return "form/login";
        }
        return "home";
    }

    @GetMapping("logout")
    public String logoutMethod(HttpSession session) {

        session.removeAttribute("loggedInUserEmail");
        session.removeAttribute("loggedInUserName");
        session.removeAttribute("loggedInUserRole");
        return "home";
    }
    
    @GetMapping("/my-account")
    public String myAccountPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser"); // Correct key

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        return "myAccount";
    }

    @PostMapping("/upload-profile-pic")
public String uploadProfilePic(@RequestParam("profilePic") MultipartFile file,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
    if (file.isEmpty()) {
        redirectAttributes.addFlashAttribute("message", "Please select a file to upload.");
        return "redirect:/my-account";
    }

    try {
        // Ensure the upload directory exists
        String uploadDir = "src/main/resources/static/uploads/";
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath); // ✅ Create the directory if it doesn't exist
        }

        // Generate unique file name
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);

        // Save the file
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Save file path to user or session (example)
        session.setAttribute("profilePicPath", "/uploads/" + fileName);

        redirectAttributes.addFlashAttribute("message", "Profile picture uploaded successfully.");
    } catch (IOException e) {
        e.printStackTrace();
        redirectAttributes.addFlashAttribute("message", "Error uploading profile picture.");
    }

    return "redirect:/my-account";
}



    

    
}
