package com.pluralsight.helperclasses;

import java.util.Scanner;

public class InputHelper {

    private Scanner scanner;
    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }


    public int readInt(int minimum, int maximum) {
        while (true) {

            System.out.print("Enter your selection: ");
            String input = scanner.nextLine().trim();
            try {

                int choice = Integer.parseInt(input);
                if (choice >= minimum && choice <= maximum) {
                    return choice;
                }

                System.out.println("Please enter a number between " + minimum + " and " + maximum + ".");

            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }


    public int readChoice(String[] options) {
        return readChoice(options, options);
    }

    public int readChoice(String[] options, String[] alternativeNames) {

        while (true) {
            System.out.print("Enter your selection: ");

            String input = scanner.nextLine().trim();
            for (int optionIndex = 0;
                 optionIndex < options.length;
                 optionIndex++) {

                if (input.equalsIgnoreCase(options[optionIndex])
                        || input.equalsIgnoreCase(
                        alternativeNames[optionIndex])
                        || input.equals(
                        String.valueOf(optionIndex + 1))) {

                    return optionIndex + 1;
                }
            }

            System.out.println("Invalid selection. Please try again.");
        }
    }

    public String chooseOption(String message,
                               String[] options) {

        System.out.println();
        System.out.println(message);

        for (int optionIndex = 0;
             optionIndex < options.length;
             optionIndex++) {

            System.out.println((optionIndex + 1) + ") " + options[optionIndex]);
        }

        int choice = readChoice(options);
        return options[choice - 1];
    }

    // Validate text input

    public String readText(String message, int minimumLength, int maximumLength) {

        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (input.length() >= minimumLength && input.length() <= maximumLength) {
                return input;
            }

            System.out.println("Please enter between " + minimumLength + " and " + maximumLength + " characters.");
        }
    }


    public String readLine(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}