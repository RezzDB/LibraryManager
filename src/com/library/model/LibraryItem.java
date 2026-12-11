package com.library.model;

import java.time.Year;

public abstract class LibraryItem implements Borrowable {
    public static final int MIN_YEAR = 1450;

    private int id;
    private String title;
    private int year;
    private String borrower; // null means available

    protected LibraryItem(String title, int year) {
        setTitle(title);
        setYear(year);
    }

    public abstract String getDetails();
    public abstract String getAuthor();
    public abstract String getGenre();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        int currentYear = Year.now().getValue();
        if (year < MIN_YEAR || year > currentYear) {
            throw new IllegalArgumentException(
                    "Year must be between " + MIN_YEAR + " and " + currentYear + ".");
        }
        this.year = year;
    }

    public String getBorrower() {
        return borrower;
    }

    @Override
    public void borrow(String name) {
        if (isBorrowed()) {
            throw new IllegalStateException("This item is already borrowed.");
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        borrower = name;
    }

    @Override
    public void returnItem() {
        if (!isBorrowed()) {
            throw new IllegalStateException("This item is not borrowed.");
        }
        borrower = null;
    }

    @Override
    public boolean isBorrowed() {
        return borrower != null;
    }

    public String getStatus() {
        return isBorrowed() ? "Borrowed by " + borrower : "Available";
    }

    @Override
    public String toString() {
        return title + " (" + year + ") - " + getStatus();
    }
}