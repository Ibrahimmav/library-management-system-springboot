package com.Library.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Library.project.model.User;


public interface UserRepository extends JpaRepository<User, Long> {

    User findByMailId(String mailId);
    
}
