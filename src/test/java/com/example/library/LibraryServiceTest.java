package com.example.library;

import com.example.library.model.Book;
import com.example.library.service.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

    private LibraryService libraryService;

    @BeforeEach
    void setUp() {
        libraryService = new LibraryService();
    }

    @Test
    void shouldAddBookToLibrary() {
        Book book = libraryService.addBook("The Hobbit", "J.R.R. Tolkien", 1937);

        List<Book> books = libraryService.getAllBooks();

        assertEquals(1, books.size());
        assertEquals("The Hobbit", book.getTitle());
        assertEquals("J.R.R. Tolkien", book.getAuthor());
        assertEquals(1937, book.getYear());
        assertFalse(book.isBorrowed());
    }

    @Test
    void shouldFindBooksByTitle() {
        libraryService.addBook("The Hobbit", "J.R.R. Tolkien", 1937);
        libraryService.addBook("Harry Potter", "J.K. Rowling", 1997);

        List<Book> results = libraryService.searchBooksByTitle("hobbit");

        assertEquals(1, results.size());
        assertEquals("The Hobbit", results.get(0).getTitle());
    }

    @Test
    void shouldFindBooksByAuthor() {
        libraryService.addBook("The Hobbit", "J.R.R. Tolkien", 1937);
        libraryService.addBook("The Lord of the Rings", "J.R.R. Tolkien", 1954);
        libraryService.addBook("Harry Potter", "J.K. Rowling", 1997);

        List<Book> results = libraryService.searchBooksByAuthor("tolkien");

        assertEquals(2, results.size());
    }

    @Test
    void shouldBorrowBook() {
        Book book = libraryService.addBook("The Hobbit", "J.R.R. Tolkien", 1937);

        Book borrowedBook = libraryService.borrowBook(book.getId());

        assertTrue(borrowedBook.isBorrowed());
    }

    @Test
    void shouldReturnBorrowedBook() {
        Book book = libraryService.addBook("The Hobbit", "J.R.R. Tolkien", 1937);
        libraryService.borrowBook(book.getId());

        Book returnedBook = libraryService.returnBook(book.getId());

        assertFalse(returnedBook.isBorrowed());
    }

    @Test
    void shouldThrowExceptionWhenBookNotFoundForBorrowing() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> libraryService.borrowBook(999L)
        );

        assertEquals("Book not found.", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenBorrowingAlreadyBorrowedBook() {
        Book book = libraryService.addBook("The Hobbit", "J.R.R. Tolkien", 1937);
        libraryService.borrowBook(book.getId());

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> libraryService.borrowBook(book.getId())
        );

        assertEquals("Book is already borrowed.", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenReturningBookThatIsNotBorrowed() {
        Book book = libraryService.addBook("The Hobbit", "J.R.R. Tolkien", 1937);

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> libraryService.returnBook(book.getId())
        );

        assertEquals("Book is not borrowed.", exception.getMessage());
    }
}
