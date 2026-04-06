package com.example.library.model;

public class Book {

    private Long id;
    private String title;
    private String author;
    private int year;
    private boolean isBorrowed;

    public Book(Long id, String title, String author, int year) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }

        if (year < 0) {
            throw new IllegalArgumentException("Year must be a positive number.");
        }

        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isBorrowed = false;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrow() {
        this.isBorrowed = true;
    }

    public void giveBack() {
        this.isBorrowed = false;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year=" + year +
                ", isBorrowed=" + isBorrowed +
                '}';
    }
}
