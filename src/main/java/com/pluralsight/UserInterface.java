package com.pluralsight;

import com.pluralsight.helperclasses.BodyCareMenu;
import com.pluralsight.helperclasses.InputHelper;
import com.pluralsight.helperclasses.PerfumeMenu;
import com.pluralsight.products.BodyOil;
import com.pluralsight.products.Product;
import com.pluralsight.products.ScentedCandle;
import java.io.IOException;
import java.util.Scanner;

public class UserInterface {

    private Scanner scanner;
    private InputHelper inputHelper;
    private PerfumeMenu perfumeMenu;
    private BodyCareMenu bodyCareMenu;
    private Receipt receipt;

    public UserInterface() {

        scanner = new Scanner(System.in);
        inputHelper = new InputHelper(scanner);
        perfumeMenu = new PerfumeMenu(inputHelper);
        bodyCareMenu = new BodyCareMenu(inputHelper);
        receipt = new Receipt();
    }

    public void displayHomeScreen() {

        boolean running = true;
        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("          N O T E  T O  S E L F");
            System.out.println("========================================");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = inputHelper.readInt(0, 1);
            switch (choice) {

                case 1:

                    Order order = new Order();

                    displayOrderScreen(order);

                    break;

                case 0:

                    System.out.println("Thank you for visiting Note to Self!");

                    running = false;

                    break;
            }
        }

        scanner.close();
    }

    public void displayOrderScreen(Order order) {

        boolean ordering = true;
        while (ordering) {

            System.out.println();

            // Only display order summary after a product has been added

            if (!order.isEmpty()) {
                System.out.println(
                        "========== YOUR ORDER ==========");

                System.out.println(order.getSummary());

                System.out.println();
            }

            System.out.println("1) Add products");
            System.out.println("2) Add Body Care");
            System.out.println("3) Add Scented Candle");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel ");

            int choice = inputHelper.readInt(0, 4);

            switch (choice) {

                case 1:

                    BodyOil.Perfume perfume = perfumeMenu.selectPerfume();
                    confirmProduct(order, perfume);
                    break;

                case 2:

                    Product bodyCareProduct = bodyCareMenu.selectBodyCare();
                    confirmProduct(order, bodyCareProduct);
                    break;

                case 3:

                    ScentedCandle candle = bodyCareMenu.selectScentedCandle();
                    confirmProduct(order, candle);
                    break;

                case 4:

                    if (checkout(order)) {
                        ordering = false;
                    }
                    break;

                case 0:

                    order.clearOrder();
                    System.out.println("Your order has been canceled.");
                    ordering = false;
                    break;
            }
        }
    }



    private void confirmProduct(Order order, Product product) {

        // Customer returned without selecting a product

        if (product == null) {

            return;
        }

        System.out.println();
        System.out.println(product);
        System.out.println();
        System.out.println("1) Add to Order");
        System.out.println("0) Cancel");

        int choice = inputHelper.readInt(0, 1);

        if (choice == 1) {

            order.addProduct(product);
            System.out.println();
            System.out.println(product.getName() + " has been added!");

        } else {

            System.out.println("Product selection canceled.");
        }
    }


    private boolean checkout(Order order) {

        if (order.isEmpty()) {

            System.out.println();
            System.out.println("Please add at least one product before checkout.");

            return false;
        }

        System.out.println();
        System.out.println("========== CHECKOUT ==========");
        System.out.println(order.getSummary());

        System.out.println();
        System.out.println("1) Confirm Order");
        System.out.println("0) Cancel Order");

        int choice = inputHelper.readInt(0, 1);

        if (choice == 0) {

            order.clearOrder();
            System.out.println("Your order has been canceled.");

            return true;
        }

        try {

            String receiptPath = receipt.saveReceipt(order);

            System.out.println();

            System.out.println("Order successfully completed!");
            System.out.println("Receipt saved to: " + receiptPath);
            System.out.println();
            System.out.println("Thank you for shopping with Note to Self!");
            System.out.println("Your scent. Your story. Your signature.");
            order.clearOrder();

            return true;

        } catch (IOException exception) {

            System.out.println("Unable to save your receipt.");
            System.out.println(exception.getMessage());
            System.out.println("Please retry checkout.");
            return false;
        }
    }
}