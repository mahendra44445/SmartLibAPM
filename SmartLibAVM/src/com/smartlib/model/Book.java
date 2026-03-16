package com.smartlib.model;

public class Book {

    private int isbn;
    private String title;
    private String author;
    private int issueCount;

    public Book(int isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.issueCount = 0;
    }

    public int getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public int getIssueCount() {
        return issueCount;
    }

    public void issueBook() {
        issueCount++;
    }

    public void display() {
        System.out.println(isbn + " | " + title + " | " + author + " | Issues: " + issueCount);
    }
}