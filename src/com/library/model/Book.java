package com.library.model;

public class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(String title, String author, int year, String genre) {
        super(title, year);
        setAuthor(author);
        setGenre(genre);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre.isBlank()) {
            throw new IllegalArgumentException("Genre cannot be empty.");
        }
        this.genre = genre;
    }

    public String getDetails() {
        return "Book\nTitle: " + getTitle() + "\nAuthor: " + author + "\nYear: " + getYear()
                + "\nGenre: " + genre + "\nStatus: " + getStatus();
    }
}