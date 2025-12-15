package model;

/**
 * Représente le bibliothécaire.
 * Il a des droits supplémentaires (gestion des livres).
 */
public class Librarian extends Person {

    public Librarian(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "LIBRARIAN";
    }
}
