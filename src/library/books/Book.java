package library.books;

public class Book {

    public int bookId;
    public String title;

    public Book(int bookId, String title) {
        this.bookId = bookId;
        this.title = title;
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
    }
}