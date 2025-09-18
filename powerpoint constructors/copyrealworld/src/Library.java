// Library.java
public class Library {
    public static void main(String[] args) {
        // Original book
        Book originalBook = new Book("Java Programming", "Mahindra", 500);
        System.out.print("Original Book: ");
        originalBook.displayBook();

        // Clone/copy book
        Book copyBook = new Book(originalBook);  // using copy constructor
        System.out.print("Cloned Book: ");
        copyBook.displayBook();
    }
}
