// Book.java
public class Book {
    private String title;
    private String author;
    private int pages;

    // Regular constructor
    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    // Copy constructor
    public Book(Book original) {
        this.title = original.title;
        this.author = original.author;
        this.pages = original.pages;
    }

    public void displayBook() {
        System.out.println("Title: " + title + ", Author: " + author + ", Pages: " + pages);
    }
}
