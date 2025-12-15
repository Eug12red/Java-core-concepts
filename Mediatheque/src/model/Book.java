package model;

/**
 * Représente un livre dans la médiathèque.
 */
public class Book {

    private String isbn;
    private String title;
    private String author;
    private boolean available;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrow() {
        this.available = false;
    }

    public void giveBack() {
        this.available = true;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + (available ? "Available" : "Borrowed") + ")";
    }
}
