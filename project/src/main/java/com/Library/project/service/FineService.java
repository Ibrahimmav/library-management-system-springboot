package com.Library.project.service;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.Library.project.model.BorrowedBooks;
import com.Library.project.repository.BorrowedBookRepository;
import com.Library.project.repository.UserRepository;

@Service
public class FineService {

    @Autowired 
    BorrowedBookRepository borrowedBookRepository;

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    UserRepository userRepository;

    // Runs every minute
    @Scheduled(cron = "0 0 9 * * ?")
    public void checkFine() {
        List<BorrowedBooks> borrowedBooks = borrowedBookRepository.findAll();

        for (BorrowedBooks book : borrowedBooks) {
            if (book.getDueDateTime() != null &&
                book.getDueDateTime().isBefore(LocalDateTime.now()) &&
                book.getReturnDateTime() == null && book.isReturned()== false) {

                long overDueDays = ChronoUnit.DAYS.between(book.getDueDateTime(), LocalDateTime.now());

                System.out.println("Fine updated for book ID " +overDueDays + "/n \n \n\n\n\n\n\n\n\n\n\n\n\n\\n\n\n\n\n\n");
                int fine = (int) (overDueDays * 100);

                System.out.println("Fine updated for book ID " + fine + "/n \n \n\n\n\n\n\n\n\n\n\n\n\n\\n\n\n\n\n\n");

                if (fine > book.getFineAmount()) {
                    book.setFineAmount(fine);
                    borrowedBookRepository.save(book);
                    System.out.println("Fine updated for book ID " + book.getId() + ": ₹" + fine);
                }

                String email = book.getUser().getMailId();
                String name = book.getUser().getUserName();
                String bookTitle = book.getBook().getBookTitle();

                book.getUser().setFineAmount(fine);
                userRepository.save(book.getUser());

                sendFineMail(email, name, bookTitle, fine);
                System.out.println("Mail sent to " + email + " for book: " + bookTitle);
            }
        }
    }

    public void sendFineMail(String to, String name, String bookTitle, int fineAmount) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("ibrahimmav4@gmail.com");
        message.setTo(to);
        message.setSubject("Library Book Fine Alert");
        message.setText("Dear " + name + ",\n\n"
                + "You have an overdue book: \"" + bookTitle + "\".\n"
                + "Your current fine is ₹" + fineAmount + ".\n"
                + "Please return the book as soon as possible.\n\n"
                + "Regards,\nLibrary Team");

        mailSender.send(message);
    }
}
