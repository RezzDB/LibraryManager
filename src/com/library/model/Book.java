package com.library.model;

public class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(String title, String author, int year, String genre) {
        super(title, year);
        this.author = author;
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDetails(){
        return "";
    }
}