package com.example.bookstoreapp;

public class Books {
    private String id;
    private String bookTitle;
    private String author;
    private String isbn;
    private String description;

    public Books() {
    }

    public Books(String id, String bookTitle, String author, String isbn, String description) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.author = author;
        this.isbn = isbn;
        this.description = description;
    }

    public String getId() { return id; }
    public String getBookTitle() { return bookTitle; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getDescription() { return description; }
}
