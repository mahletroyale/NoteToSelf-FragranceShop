package com.pluralsight.products;

public abstract class BodyCareProduct extends Product {

    private int size;
    private String scent;
    public BodyCareProduct(String name, int size, String scent) {
        super(name);
        this.size = size;
        this.scent = scent;
    }

    public int getSize() {
        return size;
    }

    public String getScent() {
        return scent;
    }

    public void setScent(String scent) {
        this.scent = scent;
    }

    @Override
    public String getDetails() {

        return getName() + " | " + size + " mL" + " | " + scent;
    }
}