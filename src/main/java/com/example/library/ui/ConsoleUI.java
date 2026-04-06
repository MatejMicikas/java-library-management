package com.example.library.ui;

import com.example.library.model.Book;
import com.example.library.service.LibraryService;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private final LibraryService libraryService;
    private final Scanner scanner;

    public ConsoleUI(LibraryService libraryService) {

        this.libraryService = libraryService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        boolean running = true;

        System.out.println("Welcome to Library Management System!");

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1" -> addBook();
                    case "2" -> listAllBooks();
                    case "3" -> searchBooksByTitle();
                    case "4" -> searchBooksByAuthor();
                    case "5" -> borrowBook();
                    case "6" -> returnBook();
                    case "0" -> {
                        running = false;
                        System.out.println("Goodbye!");
                    }
                    default -> System.out.println("Invalid option. Please try again.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("========== MENU ==========");
        System.out.println("1. Add book");
        System.out.println("2. List all books");
        System.out.println("3. Search books by title");
        System.out.println("4. Search books by author");
        System.out.println("5. Borrow book");
        System.out.println("6. Return book");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void addBook() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        int year = readInt("Enter year: ");

        Book book = libraryService.addBook(title, author, year);
        System.out.println("Book added successfully:");
        printBook(book);
    }

    private void listAllBooks() {

        List<Book> books = libraryService.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }

        System.out.println("Books in library:");
        books.forEach(this::printBook);
    }

    private void searchBooksByTitle() {

        System.out.print("Enter title phrase: ");
        String phrase = scanner.nextLine();

        List<Book> results = libraryService.searchBooksByTitle(phrase);

        if (results.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        System.out.println("Search results:");
        results.forEach(this::printBook);
    }

    private void searchBooksByAuthor() {

        System.out.print("Enter author phrase: ");
        String phrase = scanner.nextLine();

        List<Book> results = libraryService.searchBooksByAuthor(phrase);

        if (results.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        System.out.println("Search results:");
        results.forEach(this::printBook);
    }

    private void borrowBook() {

        long id = readLong("Enter book id to borrow: ");

        Book book = libraryService.borrowBook(id);

        System.out.println("Book borrowed successfully:");
        printBook(book);
    }

    private void returnBook() {

        long id = readLong("Enter book id to return: ");

        Book book = libraryService.returnBook(id);

        System.out.println("Book returned successfully:");
        printBook(book);
    }

    private int readInt(String message) {

        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
    }

    private long readLong(String message) {

        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid long number.");
            }
        }
    }

    private void printBook(Book book) {

        System.out.println("----------------------------------------");
        System.out.println("ID: " + book.getId());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Year: " + book.getYear());
        System.out.println("Borrowed: " + (book.isBorrowed() ? "Yes" : "No"));
        System.out.println("----------------------------------------");
    }
}
