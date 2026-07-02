package com.example.stylenest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Product {
    private final String name;
    private final String price;
    private final int imageResource;
    private final List<String> availableSizes;

    public Product(String name, String price, int imageResource) {
        this.name = name;
        this.price = price;
        this.imageResource = imageResource;
        this.availableSizes = new ArrayList<>(Arrays.asList("Small", "Medium", "Large", "X-Large", "XX-Large"));
    }

    public Product(String name, String price, int imageResource, List<String> availableSizes) {
        this.name = name;
        this.price = price;
        this.imageResource = imageResource;
        this.availableSizes = availableSizes;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public int getImageResource() { return imageResource; }
    public List<String> getAvailableSizes() { return availableSizes; }
}