package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un utilisateur de la médiathèque.
 * Un utilisateur peut emprunter plusieurs livres.
 */
public class User extends Person {

    private List<Loan> loans;
    private static final int MAX_LOANS = 3;

    public User(int id, String name, String email) {
        super(id, name, email);
        this.loans = new ArrayList<>();
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public boolean canBorrow() {
        return loans.size() < MAX_LOANS;
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    @Override
    public String getRole() {
        return "USER";
    }
}
