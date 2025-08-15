package com.Library.project.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String studentName;
    private String studentRegNo;
    private String studentDept;
    private int studentyear;
    private String studentEmail;
    private String StudentPassword;
    
    
}
