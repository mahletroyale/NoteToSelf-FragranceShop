package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {

    public String saveReceipt(Order order) throws IOException {

        // Create receipts folder if it does not exist
        File folder = new File("receipts");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        // Get the current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();


        DateTimeFormatter fileFormatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = currentDateTime.format(fileFormatter) + ".txt";

        File receiptFile = new File(folder, fileName);

        // Prevent existing receipts from being overwritten
        if (!receiptFile.createNewFile()) {
            throw new IOException("Receipt already exists. Please retry.");
        }

        // Format the date displayed inside the receipt
        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("MMMM dd, yyyy - hh:mm a");

        // Write the receipt
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(receiptFile))) {

            writer.write("========================================");
            writer.newLine();

            writer.write("          N O T E  T O  S E L F");
            writer.newLine();

            writer.write("Your scent. Your story. Your signature.");
            writer.newLine();

            writer.write("========================================");
            writer.newLine();
            writer.newLine();

            writer.write("Date: "
                    + currentDateTime.format(dateFormatter));

            writer.newLine();
            writer.newLine();

            writer.write(order.getSummary());

            writer.newLine();
            writer.newLine();
            writer.write("========================================");
            writer.newLine();
            writer.write("Thank you for shopping with Note to Self!");
            writer.newLine();
            writer.write("Because no one should smell exactly like you.");
            writer.newLine();

            writer.write("========================================");
        }

        return receiptFile.getPath();
    }
}