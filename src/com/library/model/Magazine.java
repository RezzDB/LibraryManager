package com.library.model;

public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, int year, int issueNumber) {
        super(title, year);
        setIssueNumber(issueNumber);
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Invalid isssue number.");
        }
        this.issueNumber = issueNumber;
    }

    public String getAuthor() {
        return "-";
    }

    public String getGenre() {
        return "Magazine";
    }

    public String getDetails() {
        return "Magazine\nTitle: " + getTitle() + "\nIssue: " + issueNumber + "\nYear: " + getYear()
                + "\nStatus: " + getStatus();
    }
}