package com.example.introCsie.exercise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {
    private final List<Book> books;
    private final List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        books.add(book);
    }

    public void addMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        members.add(member);
    }

    public void borrowBook(Member member, Book book) {
        validateKnownMember(member);
        validateKnownBook(book);

        if (book.isBorrowed()) {
            throw new IllegalArgumentException("Book is already borrowed");
        }

        book.markAsBorrowed();
        member.borrowBook(book);
    }

    public void returnBook(Member member, Book book) {
        validateKnownMember(member);
        validateKnownBook(book);

        if (!member.getBorrowedBooks().contains(book)) {
            throw new IllegalArgumentException("This member did not borrow this book");
        }

        book.markAsReturned();
        member.returnBook(book);
    }

    private void validateKnownMember(Member member) {
        if (!members.contains(member)) {
            throw new IllegalArgumentException("Member is not registered in this library");
        }
    }

    private void validateKnownBook(Book book) {
        if (!books.contains(book)) {
            throw new IllegalArgumentException("Book is not registered in this library");
        }
    }
}
