package com.Library.project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String profilePicturePath;
    private String mailId;
    private String userName;
    private String password;
    private String role;
    private int fineAmount;
    private int noOfBooksBorrowed;

    public void addFineAmount(int amount){
        this.fineAmount += amount;
    }

    public void addNoOfBooksBorrowed(int num){
        this.noOfBooksBorrowed += num; 
    }

    public void minNoOfBooksBorrowed(int num){
        this.noOfBooksBorrowed -= num; 
    }

    public User(){}

    public User(String mailId, String userName, String password, String role){
        this.mailId = mailId;
        this.userName = userName;
        this.password = password;
        this.role = role;
    }


}
