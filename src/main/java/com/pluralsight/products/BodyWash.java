package com.pluralsight.products;

import java.math.BigDecimal;

public class BodyWash extends BodyCareProduct {
    public BodyWash(int size, String scent) {

        super("Body Wash", size, scent);
        if (size != 100 && size != 200 && size != 300) {

            throw new IllegalArgumentException("Invalid body wash size.");
        }
    }

    @Override
    public BigDecimal getPrice() {

        if (getSize() == 100) {
            return new BigDecimal("12.00");

        } else if (getSize() == 200) {
            return new BigDecimal("20.00");

        } else {
            return new BigDecimal("28.00");
        }
    }
}
