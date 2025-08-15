package com.Library.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.Library.project.model.Book;
import com.Library.project.repository.bookRepository;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class bookController {

    @Autowired
    private bookRepository bookrepo;

    @GetMapping("/add-book")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "form/addBook";
    }

    @PostMapping("/add-book")
    public String addBook(@ModelAttribute Book Book) {
        bookrepo.save(Book);
        return "form/addBook";
    }

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", bookrepo.findAll());
        return "listBooks";
    }

    @PostMapping("/search")
    public String searchMeth0d(@RequestParam("searchinp") String str, Model model) {
        //model.addAttribute("books", bookrepo.findByBookTitleContainingIgnoreCase(str));
        model.addAttribute("books", bookrepo.findByBookTitleContainingIgnoreCaseOrBookAuthorContainingIgnoreCase(str,str));
        return "listBooks";
    }
    
    @GetMapping("/update-book-details")
    public String showUpdateForm(@RequestParam("id") long id, Model model) {
        Book book = bookrepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid book ID: " + id));
        model.addAttribute("book", book);
        return "form/updateBookDetails"; // your HTML/Thymeleaf page
    }

    
    @PostMapping("/update-book")
    public String updateBook(@ModelAttribute("book") Book book) {
        bookrepo.save(book); 
        return "redirect:/books";
    }


}
