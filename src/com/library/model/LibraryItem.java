package com.library.model;

public abstract class LibraryItem {
    private int id;
    private String title;
    private int year;

    protected LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public abstract String getDetails();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}