package com.pluralsight.products;

import java.math.BigDecimal;

public class BodyLotion extends BodyCareProduct {
    public BodyLotion(int size, String scent) {
        super("Body Lotion", size, scent);

        if (size != 50 && size != 100 && size != 200) {

            throw new IllegalArgumentException(
                    "Invalid body lotion size.");
        }
    }

    @Override
    public BigDecimal getPrice() {
        if (getSize() == 50) {
            return new BigDecimal("10.00");

        } else if (getSize() == 100) {
            return new BigDecimal("18.00");

        } else {
            return new BigDecimal("30.00");
        }
    }
}