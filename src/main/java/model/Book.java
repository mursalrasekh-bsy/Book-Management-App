package model;

import java.sql.Timestamp;

public class Book {

    private int id;
    private String title;
    private String author;
    private BookGenre genre;
    private double price;
    private int publishedYear;
    private Timestamp createdAt;


    public Book() {
    }


    public Book(int id, String title, String author, BookGenre genre,
                double price, int publishedYear, Timestamp createdAt) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
        this.publishedYear = publishedYear;
        this.createdAt = createdAt;
    }


    public Book(String title, String author, BookGenre genre, double price, int year) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
        this.publishedYear = year;
        this.createdAt = new Timestamp(System.currentTimeMillis());
    }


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

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public BookGenre getGenre() {
        return genre;
    }

    public void setGenre(BookGenre genre) {
        this.genre = genre;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre=" + genre +
                ", price=" + price +
                ", publishedYear=" + publishedYear +
                ", createdAt=" + createdAt +
                '}';
    }
}