package model;

/**
 * Classe abstraite représentant une personne dans la médiathèque.
 * Elle factorise les attributs communs aux utilisateurs et au bibliothécaire.
 */
public abstract class Person {

    protected int id;
    protected String name;
    protected String email;

    public Person(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Encapsulation : accès contrôlé aux attributs
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Méthode abstraite : chaque rôle peut avoir un comportement différent
    public abstract String getRole();
}
