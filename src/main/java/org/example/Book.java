package org.example;

public class Book extends Product {
    public String author;

    public Book(String name, int price, String author) {
        super(name, price);
        this.author = author;
    }
    @Override
    public String getInfo() {
        return name+price+author;
    }
}
