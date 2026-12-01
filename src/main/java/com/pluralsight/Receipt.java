package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {

    public String saveReceipt(Order order) throws IOException {

        if (order.isEmpty()) {
            throw new IllegalArgumentException(
                    "Cannot save an empty order.");
        }



        File receiptsFolder = new File("receipts");
        if (!receiptsFolder.exists()) {
            if (!receiptsFolder.mkdirs()) {
                throw new IOException("Could not create receipts folder.");
            }
        }



        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter fileFormatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        DateTimeFormatter receiptFormatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy - hh:mm:ss a");

        String fileName = now.format(fileFormatter) + ".txt";

        File receiptFile = new File(receiptsFolder, fileName);

        if (!receiptFile.createNewFile()) {

            throw new IOException("com.pluralsight.Receipt already exists. Please retry.");
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(receiptFile))) {

            writer.write(
                    "================================");

            writer.newLine();

            writer.write("         NOTE TO SELF");

            writer.newLine();

            writer.write(
                    "Because no one should smell exactly like you.");

            writer.newLine();

            writer.write(
                    "================================");

            writer.newLine();

            writer.write("Date: " + now.format(receiptFormatter));

            writer.newLine();
            writer.newLine();
            writer.write(order.getSummary());
            writer.newLine();
            writer.newLine();

            writer.write("Thank you for shopping with Note to Self!");

            writer.newLine();

            writer.write("Your scent. Your story. Your signature.");
        }

        return receiptFile.getPath();
    }
}
