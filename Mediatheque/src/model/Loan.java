package model;

import java.time.LocalDate;

/**
 * Représente un emprunt de livre.
 * Lie un utilisateur à un livre sur une période donnée.
 */
public class Loan {

    private Book book;
    private User user;
    private LocalDate loanDate;
    private LocalDate returnDate;

    public Loan(Book book, User user) {
        this.book = book;
        this.user = user;
        this.loanDate = LocalDate.now();
        this.returnDate = null;
    }

    public Book getBook() {
        return book;
    }

    public User getUser() {
        return user;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void closeLoan() {
        this.returnDate = LocalDate.now();
    }
}
