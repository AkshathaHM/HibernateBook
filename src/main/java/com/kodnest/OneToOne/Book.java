package com.kodnest.OneToOne;

import java.util.Objects;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.OneToOne;
import javax.persistence.JoinColumn;
import javax.persistence.CascadeType;

@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String name;

    @Column
    private int price;

    @Column(name = "no_of_pages")
    private int noOfPages;

    // FOREIGN KEY → author(id)
    @OneToOne
    @JoinColumn(name = "author_id", referencedColumnName = "id")
    private Author author;

    public Book() {}

    public Book(int id, String name, int price, int noOfPages, Author author) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.noOfPages = noOfPages;
        this.author = author;
    }

    public Book(String name, int price, int noOfPages, Author author) {
        this.name = name;
        this.price = price;
        this.noOfPages = noOfPages;
        this.author = author;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    public int getNoOfPages() {
        return noOfPages;
    }
    public void setNoOfPages(int noOfPages) {
        this.noOfPages = noOfPages;
    }

    public Author getAuthor() {
        return author;
    }
    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, noOfPages, author);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Book other = (Book) obj;
        return id == other.id && price == other.price &&
                noOfPages == other.noOfPages &&
                Objects.equals(name, other.name) &&
                Objects.equals(author, other.author);
    }

    @Override
    public String toString() {
        return "Book [id=" + id + ", name=" + name + ", price=" + price +
                ", noOfPages=" + noOfPages + ", author=" + author + "]";
    }
}
