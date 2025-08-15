package com.Library.project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookTitle;
    private String bookAuthor;
    private String bookGenre;
    private String bookLanguage;

    private String bookYear;
    private String bookPrice;
    private Integer bookQty;

}
