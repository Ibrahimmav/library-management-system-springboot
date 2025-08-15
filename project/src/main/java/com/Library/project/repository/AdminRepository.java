package com.Library.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Library.project.model.Admin;


public interface AdminRepository extends JpaRepository<Admin,Long> {

    Admin findByAdminEmail(String adminEmail);
    
}
