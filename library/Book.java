package com.example.library;

public class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(String id, String title, String author, String genre) {
        super(id, title);
        this.author = author;
        this.genre = genre;
    }

    @Override
    public String getDetails() {
        return "Book: " + getTitle() + " by " + author + ", Genre: " + genre;
    }
}