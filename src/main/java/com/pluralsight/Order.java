package com.pluralsight;

import com.pluralsight.products.Product;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {

    private ArrayList<Product> products;
    public Order() {
        products = new ArrayList<>();
    }

    public ArrayList<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public int getProductCount() {
        return products.size();
    }

    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;
        for (Product product : products) {
            total = total.add(product.getPrice());
        }
        return total;
    }


    public void clearOrder() {
        products.clear();
    }

    public String getSummary() {

        StringBuilder summary = new StringBuilder();
        if (products.isEmpty()) {
            summary.append("Your order is empty.\n");

        } else {

            int itemNumber = 1;

            for (Product product : products) {

                summary.append(itemNumber)
                        .append(") ")
                        .append(product)
                        .append("\n");

                summary.append(
                        "--------------------------------\n");

                itemNumber++;
            }
        }

        summary.append("Total items: ").append(getProductCount()).append("\n");
        summary.append("ORDER TOTAL: $").append(getTotal().setScale(2));
        return summary.toString();
    }
}
