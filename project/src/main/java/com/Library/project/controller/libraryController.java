package com.Library.project.controller;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Library.project.model.Book;
import com.Library.project.model.BorrowedBooks;
import com.Library.project.model.User;
import com.Library.project.repository.BorrowedBookRepository;
import com.Library.project.repository.UserRepository;
import com.Library.project.repository.bookRepository;

import jakarta.servlet.http.HttpSession;




@Controller
public class libraryController {

    @Autowired 
    UserRepository userRepository;

    @Autowired
    bookRepository bookRepo;

    @Autowired
    BorrowedBookRepository borrowedBookRepository;

    @RequestMapping("/")
    public String getMethodName() {
        return "home";
    }

    @GetMapping("borrow-book")
    public String borrowBook(@RequestParam("id") long bookId, HttpSession session, Model model, RedirectAttributes redirect) {
        String email = (String) session.getAttribute("loggedInUserEmail");
        if(email == null){
            return "redirect:/login";
        }
        User user = userRepository.findByMailId(email);
        if(user == null){
            return "redirect:/login";
        }
        if(user.getNoOfBooksBorrowed() >= 4){
            redirect.addFlashAttribute("successMessage", "Cannot borrow more than 4 books");
            return "redirect:/books";
        }
        Optional<Book> book = bookRepo.findById(bookId);
        if(book.isEmpty()){
            return "redirect:/books";
        }
        Book bk = book.get();
        BorrowedBooks borrowedBooks = new BorrowedBooks(bk, user, LocalDateTime.now());
        bk.setBookQty(bk.getBookQty() - 1);
        bookRepo.save(bk);
        borrowedBookRepository.save(borrowedBooks);
        user.addNoOfBooksBorrowed(1);
        userRepository.save(user);
        redirect.addFlashAttribute("successMessage", "Book borrowed successfully!");
        return "redirect:/books";
    }

    @GetMapping("display-my-borrowed-books")
    public String displayMyBorrowedBooks(HttpSession session, Model model) {
        String email = (String) session.getAttribute("loggedInUserEmail");
        if(email == null){
            return "redirect:/login";
        }
        User user = userRepository.findByMailId(email);
        List<BorrowedBooks> borrowedBooks = borrowedBookRepository.findByUserAndIsReturned(user, false); 
        model.addAttribute("borrowBooks", borrowedBooks);
        return "myBorrowedBookList";
    }

    @GetMapping("display-books-with-fine")
    public String displayBooksWithFine(HttpSession session, Model model) {
        String email = (String) session.getAttribute("loggedInUserEmail");
        if(email == null){
            return "redirect:/login";
        }
        User user = userRepository.findByMailId(email);
        List<BorrowedBooks> borrowedBooksWithFine = borrowedBookRepository.findByUserAndFineAmountGreaterThan(user, 0);
        model.addAttribute("booksWithFine", borrowedBooksWithFine);
        return "form/payFineDisplay";
    }

    @GetMapping("return-book")
    public String returnBook(@RequestParam("id") long borrowedbookId, HttpSession session) {
        Optional<BorrowedBooks> borrow = borrowedBookRepository.findById(borrowedbookId);
        BorrowedBooks borrowedBk = borrow.get();
        borrowedBk.setReturnDateTime(LocalDateTime.now());
        borrowedBk.getBook().setBookQty(borrowedBk.getBook().getBookQty() + 1);
        borrowedBk.setReturned(true);
        bookRepo.save(borrowedBk.getBook());
        borrowedBookRepository.save(borrowedBk);
        String email = (String) session.getAttribute("loggedInUserEmail");
        User user = userRepository.findByMailId(email);
        user.minNoOfBooksBorrowed(1);
        userRepository.save(user);
        return "redirect:/display-my-borrowed-books";
    }

    @PostMapping("payFine")
    public String payFine(@RequestParam("id") long borrowedbookId, HttpSession session, Model model, RedirectAttributes redirect) {
        String email = (String) session.getAttribute("loggedInUserEmail");
        if (email == null) {
            return "redirect:/login";
        }
        Optional<BorrowedBooks> borrow = borrowedBookRepository.findById(borrowedbookId);
        if (borrow.isEmpty()) {
            redirect.addFlashAttribute("error", "Borrowed book not found.");
            return "redirect:/display-my-borrowed-books";
        }
        BorrowedBooks borrowedBk = borrow.get();
        if (borrowedBk.getFineAmount() == 0 || borrowedBk.getFineAmount() <= 0) {
            redirect.addFlashAttribute("message", "No fine to pay for this book.");
            return "redirect:/display-my-borrowed-books";
        }
        borrowedBk.setFinePaidStatus(true);
        borrowedBk.setFineAmount(0);
        borrowedBookRepository.save(borrowedBk);
        model.addAttribute("fineAmount", borrowedBk.getFineAmount());
    
        model.addAttribute("bookTitle", borrowedBk.getBook().getBookTitle());
        model.addAttribute("success", "Fine paid successfully.");
        return "form/payFineDisplay";
    }

}
