package com.pluralsight.products;

import java.math.BigDecimal;

public class ScentedCandle extends Product {

    private String scent;
    public ScentedCandle(String scent) {

        super("Scented Candle");
        this.scent = scent;
    }

    public String getScent() {
        return scent;
    }

    public void setScent(String scent) {
        this.scent = scent;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("25.00");
    }

    @Override
    public String getDetails() {
        return getName() + " | " + scent;
    }
}