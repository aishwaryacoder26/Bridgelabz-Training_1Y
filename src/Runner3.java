import library.books.Book;
import library.members.Member;
import library.transactions.Transaction;

public class Runner3 {

    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming");
        b1.displayBook();

        System.out.println();

        Member m1 = new Member(1, "Aishwarya");
        m1.displayMember();

        Transaction t = new Transaction();
        t.issueBook(b1, m1);
    }
}