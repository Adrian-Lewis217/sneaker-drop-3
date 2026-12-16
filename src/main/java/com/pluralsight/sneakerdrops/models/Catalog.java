package com.pluralsight.sneakerdrop.models;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private List<Sneaker> sneakers;
    private List<Brand> brands;

    public Catalog(List<Sneaker> sneakers, List<Brand> brands) {
        this.sneakers = new ArrayList<>();
        this.brands = new ArrayList<>();
    }

    public List<Sneaker> getSneakers() {
        return sneakers;
    }

    public List<Brand> getBrands() {
        return brands;
    }
}
