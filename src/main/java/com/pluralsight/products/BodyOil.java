package com.pluralsight.products;

import java.math.BigDecimal;
import java.util.ArrayList;

public class BodyOil extends BodyCareProduct {
    public BodyOil(int size, String scent) {

        super("Body Oil", size, scent);
        if (size != 30 && size != 60 && size != 100) {
            throw new IllegalArgumentException("Invalid body oil size.");
        }
    }

    @Override
    public BigDecimal getPrice() {

        if (getSize() == 30) {
            return new BigDecimal("12.00");

        } else if (getSize() == 60) {
            return new BigDecimal("20.00");

        } else {
            return new BigDecimal("28.00");
        }
    }

    public static class BodyWash extends BodyCareProduct {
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

}