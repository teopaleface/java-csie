package com.example.introCsie.exercise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
    private final String name;
    private final List<Book> borrowedBooks;

    public Member(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Member name cannot be empty");
        }

        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Book> getBorrowedBooks() {
        return Collections.unmodifiableList(borrowedBooks);
    }

    void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return "Member{" +
                "name='" + name + '\'' +
                ", borrowedBooks=" + borrowedBooks +
                '}';
    }
}
