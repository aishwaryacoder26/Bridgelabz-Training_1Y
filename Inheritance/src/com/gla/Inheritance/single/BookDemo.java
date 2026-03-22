package com.gla.Inheritance.single;

public class BookDemo {

    public static void main(String[] args) {

        Author book = new Author(
                "Java Programming",
                2020,
                "James Gosling",
                "Father of Java"
        );

        book.displayInfo();
    }
}