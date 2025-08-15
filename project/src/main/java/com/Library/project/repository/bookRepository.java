package com.Library.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Library.project.model.Book;
import java.util.List;



public interface bookRepository extends JpaRepository<Book, Long>{

    List<Book> findByBookTitleContainingIgnoreCase(String keyword1);
    List<Book> findByBookTitleContainingIgnoreCaseOrBookAuthorContainingIgnoreCase(String str, String str2);

}
