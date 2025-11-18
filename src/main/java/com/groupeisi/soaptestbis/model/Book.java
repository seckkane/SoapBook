package com.groupeisi.soaptestbis.model;

/**
 * Modèle représentant un livre
 * Cette classe contient toutes les informations d'un livre
 */
public class Book {
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private Integer publishedYear;
    private Double price;

    // Constructeur vide (obligatoire pour Spring)
    public Book() {
    }

    // Constructeur avec tous les paramètres
    public Book(Long id, String title, String author, String isbn, Integer publishedYear, Double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(Integer publishedYear) {
        this.publishedYear = publishedYear;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publishedYear=" + publishedYear +
                ", price=" + price +
                '}';
    }
}