package com.perpus.model;

public class Book {
    // Enkapsulasi: private attributes
    private int id; // Tambahan untuk database ID
    private String title;
    private String author;
    private String publisherName; // Representasi simpel dari class Publisher dulu

    // Constructor Kosong
    public Book() {}

    // Constructor Isi
    public Book(String title, String author, String publisherName) {
        this.title = title;
        this.author = author;
        this.publisherName = publisherName;
    }

    // Getter dan Setter (Enkapsulasi)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getPublisherName() { return publisherName; }
    public void setPublisherName(String publisherName) { this.publisherName = publisherName; }

    public void printInfo() {
        System.out.println("ID: " + id + " | Judul: " + title + " | Penulis: " + author);
    }
}