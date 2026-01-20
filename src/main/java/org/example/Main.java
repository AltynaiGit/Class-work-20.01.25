package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Product product = new Product("Any", 80);
        Book book = new Book("Шелок Хомс", 1000, "Артур Конан Дойл");
        Phone phone = new Phone("iPhone", 1200, 64);

        System.out.println(product.getInfo());
        System.out.println(book.getInfo());
        System.out.println(phone.getInfo());
    }
}
