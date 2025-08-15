package com.Library.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Library.project.model.Student;


public interface StudentRepository extends JpaRepository<Student,Long> {

    Student findByStudentEmail(String studentEmail);
     
}
