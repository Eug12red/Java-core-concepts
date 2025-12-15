package service;

import exception.BookNotAvailableException;
import model.Book;
import model.Loan;
import model.User;

/**
 * Service chargé de la logique d'emprunt et de retour.
 */
public class LoanService {

    public Loan borrowBook(Book book, User user) throws BookNotAvailableException {

        if (!book.isAvailable()) {
            throw new BookNotAvailableException("Book is already borrowed.");
        }

        if (!user.canBorrow()) {
            throw new IllegalStateException("User reached maximum loan limit.");
        }

        book.borrow();
        Loan loan = new Loan(book, user);
        user.addLoan(loan);

        return loan;
    }

    public void returnBook(Loan loan) {
        loan.closeLoan();
        loan.getBook().giveBack();
        loan.getUser().removeLoan(loan);
    }
}
