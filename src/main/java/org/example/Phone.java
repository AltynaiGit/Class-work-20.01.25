package org.example;

public class Phone extends Product {
    public int memory;

    public Phone(String name, int price, int memory) {
        super(name, price);
        this.memory = memory;
    }
    @Override
    public String getInfo() {
        return name+price+memory;
    }
}
