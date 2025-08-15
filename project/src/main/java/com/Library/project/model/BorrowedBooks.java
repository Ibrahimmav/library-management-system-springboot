package com.Library.project.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class BorrowedBooks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book Book;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    private LocalDateTime borrowDateTime;
    private LocalDateTime dueDateTime;
    private LocalDateTime returnDateTime;
    
    private int fineAmount;
    private Boolean finePaidStatus;
    private boolean isReturned;

    public BorrowedBooks(){

    }

    public BorrowedBooks(Book book, User user, LocalDateTime borrowDateTime) {
        this.Book = book;
        this.user = user;
        this.borrowDateTime = borrowDateTime;
        this.dueDateTime = borrowDateTime.plusDays(15);
    } 

}
