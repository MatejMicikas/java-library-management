package com.example.library.service;

import com.example.library.model.Book;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private final List<Book> books = new ArrayList<>();
    private long nextId = 1;

    public Book addBook(String title, String author, int year) {

        Book book = new Book(nextId++, title, author, year);
        books.add(book);
        return book;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public List<Book> searchBooksByTitle(String phrase) {

        String normalized = normalizeSearchPhrase(phrase);

        return books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(normalized))
                .toList();
    }

    public List<Book> searchBooksByAuthor(String phrase) {

        String normalized = normalizeSearchPhrase(phrase);

        return books.stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(normalized))
                .toList();
    }

    private Book findBookById(long id) {

        return books.stream()
                .filter(book -> book.getId() != null && book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Book not found."));
    }

    public Book borrowBook(long id) {

        Book book = findBookById(id);
        if (book.isBorrowed()) {
            throw new IllegalStateException("Book is already borrowed.");
        }

        book.borrow();
        return book;
    }

    public Book returnBook(long id) {

        Book book = findBookById(id);
        if (!book.isBorrowed()) {
            throw new IllegalStateException("Book is not borrowed.");
        }

        book.giveBack();
        return book;
    }

    private String normalizeSearchPhrase(String phrase) {

        if (phrase == null || phrase.isBlank()) {
            throw new IllegalArgumentException("Search phrase cannot be empty.");
        }

        return phrase.trim().toLowerCase();
    }
}
