package library.transactions;

import library.books.Book;
import library.members.Member;

public class Transaction {

    public void issueBook(Book b, Member m) {
        System.out.println("\nBook Issued Successfully!");
        System.out.println("Book: " + b.title);
        System.out.println("Issued to: " + m.name);
    }
}