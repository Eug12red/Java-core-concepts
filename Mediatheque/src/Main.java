import model.*;
import service.*;
import exception.BookNotAvailableException;

/**
 * Point d'entrée de l'application.
 * Simule le fonctionnement de la médiathèque.
 */
public class Main {

    public static void main(String[] args) {

        LibraryService libraryService = new LibraryService();
        LoanService loanService = new LoanService();

        Book book1 = new Book("123", "1984", "George Orwell");
        Book book2 = new Book("456", "Animal Farm", "George Orwell");

        libraryService.addBook(book1);
        libraryService.addBook(book2);

        User user = new User(1, "Alice", "alice@mail.com");

        try {
            Loan loan = loanService.borrowBook(book1, user);
            System.out.println("Book borrowed: " + loan.getBook());

            loanService.returnBook(loan);
            System.out.println("Book returned.");

        } catch (BookNotAvailableException e) {
            System.out.println(e.getMessage());
        }
    }
}
