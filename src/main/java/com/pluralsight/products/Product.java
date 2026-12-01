package com.pluralsight.products;
import com.pluralsight.Price;

import java.math.BigDecimal;

public abstract class Product implements Price {

    private String name;

    public Product(String name) {

        this.name = name;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    @Override
    public abstract BigDecimal getPrice();
    public abstract String getDetails();

    @Override
    public String toString() {
        return getDetails() + " | $" + getPrice().setScale(2);
    }
}
