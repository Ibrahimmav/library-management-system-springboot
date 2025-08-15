package com.Library.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Library.project.model.BorrowedBooks;
import com.Library.project.model.User;

public interface BorrowedBookRepository extends JpaRepository<BorrowedBooks, Long>{

    List<BorrowedBooks> findByUser(User user);
    List<BorrowedBooks> findByUserAndFineAmountGreaterThan(User user, int fineAmount); 
    List<BorrowedBooks> findByUserAndIsReturned(User user, boolean Returned);
    
}   
