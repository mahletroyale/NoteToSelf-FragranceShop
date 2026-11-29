import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);
    private ReceiptManager receiptManager = new ReceiptManager();



    private static final String[] REGULAR_NOTES = {
            "Vanilla",
            "Rose",
            "Lavender",
            "Bergamot",
            "Pear",
            "Coconut"
    };


    private static final String[] PREMIUM_NOTES = {
            "Oud",
            "Saffron",
            "Sandalwood",
            "Jasmine absolute"
    };

    private static final String[] FRAGRANCE_FAMILIES = {
            "Floral",
            "Woody",
            "Gourmand",
            "Fresh"
    };


    private static final String[] CONCENTRATIONS = {
            "Eau de Cologne",
            "Eau de Toilette",
            "Eau de Parfum",
            "Parfum"
    };



    private static final String[] BODY_CARE_SCENTS = {
            "Vanilla",
            "Rose",
            "Sandalwood",
            "Lavender",
            "Amber"
    };


    private static final String[] CANDLE_SCENTS = {
            "Vanilla Dream",
            "Amber Nights",
            "Rose Garden",
            "Sunday Morning"
    };




    public void displayHomeScreen() {
        boolean running = true;
        while (running) {

            System.out.println();

            System.out.println(
                    "========================================");

            System.out.println(
                    "          N O T E  T O  S E L F");

            System.out.println(
                    "========================================");

            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = readInt(0, 1);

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

            System.out.println(
                    "========== YOUR ORDER ==========");

            System.out.println(order.getSummary());

            System.out.println();

            System.out.println("1) Add Perfume");
            System.out.println("2) Add Body Care");
            System.out.println("3) Add Scented Candle");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = readInt(0, 4);

            switch (choice) {

                case 1:

                    addPerfume(order);

                    break;

                case 2:

                    addBodyCare(order);

                    break;

                case 3:

                    addScentedCandle(order);

                    break;

                case 4:

                    if (checkout(order)) {

                        ordering = false;
                    }

                    break;

                case 0:

                    order.clearOrder();

                    System.out.println(
                            "Your order has been canceled.");

                    ordering = false;

                    break;
            }
        }
    }




    private void addPerfume(Order order) {

        System.out.println();

        System.out.println(
                "========== THE FRAGRANCE BAR ==========");

        System.out.println("1) Create Custom Perfume");
        System.out.println("2) Shop Signature Perfumes");
        System.out.println("0) Return to Order");

        int choice = readInt(0, 2);

        if (choice == 0) {

            return;
        }

        Perfume perfume;

        if (choice == 1) {

            perfume = createCustomPerfume();

        } else {

            perfume = selectSignaturePerfume();
        }

        customizeFragranceNotes(perfume);

        selectConcentration(perfume);

        personalizePerfume(perfume);

        System.out.println();

        System.out.println(
                "========== YOUR CREATION ==========");

        confirmProduct(order, perfume);
    }


    // CREATE CUSTOM PERFUME

    private Perfume createCustomPerfume() {

        System.out.println();

        System.out.println("====== CREATE YOUR SIGNATURE SCENT ======");

        String fragranceFamily = chooseOption("Select a fragrance family:", FRAGRANCE_FAMILIES);

        int size = selectPerfumeSize();
        return new Perfume(size, fragranceFamily);
    }



    private int selectPerfumeSize() {

        System.out.println();

        System.out.println("Select your perfume size:");

        System.out.println(
                "1) The Mini - 30 mL - $30.00");

        System.out.println(
                "2) The Signature - 50 mL - $50.00");

        System.out.println(
                "3) The Statement - 100 mL - $80.00");

        int choice = readInt(1, 3);

        if (choice == 1) {

            return 30;

        } else if (choice == 2) {

            return 50;

        } else {

            return 100;
        }
    }


    private Perfume selectSignaturePerfume() {

        System.out.println();

        System.out.println(
                "========== SIGNATURE COLLECTION ==========");

        System.out.println(
                "1) Over My Dead Body - Woody");

        System.out.println(
                "   Oud, Saffron, Sandalwood");

        System.out.println(
                "   Premium notes: +$15.00");

        System.out.println();

        System.out.println(
                "2) All Love - Gourmand");

        System.out.println(
                "   Vanilla, Coconut, Sandalwood");

        System.out.println(
                "   Premium notes: +$5.00");

        System.out.println();

        System.out.println(
                "3) Mob Ties - Floral");

        System.out.println(
                "   Rose, Jasmine absolute, Pear");

        System.out.println(
                "   Premium notes: +$5.00");

        System.out.println();

        System.out.println(
                "4) Dreams and Nightmares - Fresh");

        System.out.println(
                "   Bergamot, Lavender, Pear");

        System.out.println(
                "   Additional note cost: $0.00");

        int choice = readInt(1, 4);

        int size = selectPerfumeSize();

        switch (choice) {

            case 1:

                return new SignaturePerfume(
                        "Midnight Muse",
                        size,
                        "Woody");

            case 2:

                return new SignaturePerfume(
                        "Vanilla Affair",
                        size,
                        "Gourmand");

            case 3:

                return new SignaturePerfume(
                        "Love Letter",
                        size,
                        "Floral");

            default:

                return new SignaturePerfume(
                        "Sunday Morning",
                        size,
                        "Fresh");
        }
    }


    private void customizeFragranceNotes(Perfume perfume) {
        boolean customizing = true;
        while (customizing) {

            System.out.println();

            System.out.println(
                    "========== FRAGRANCE NOTES ==========");

            displayCurrentNotes(perfume);

            System.out.println();

            System.out.println(
                    "1) Add Regular Fragrance Note");

            System.out.println(
                    "2) Add Premium Fragrance Note");

            System.out.println(
                    "3) Remove Fragrance Note");

            System.out.println(
                    "0) Finish Customizing Notes");

            int choice = readInt(0, 3);

            switch (choice) {

                case 1:

                    addRegularNote(perfume);

                    break;

                case 2:

                    addPremiumNote(perfume);

                    break;

                case 3:

                    removeFragranceNote(perfume);

                    break;

                case 0:

                    customizing = false;

                    break;
            }
        }
    }


    // DISPLAY CURRENT NOTES

    private void displayCurrentNotes(Perfume perfume) {

        ArrayList<FragranceNote> notes =
                perfume.getNotes();

        System.out.println("Current fragrance notes:");

        if (notes.isEmpty()) {

            System.out.println(
                    "No additional fragrance notes selected.");

        } else {

            for (FragranceNote note : notes) {

                System.out.println("- " + note);
            }
        }

        System.out.println();

        System.out.println(
                "Current perfume price: $"
                        + perfume.getPrice().setScale(2));
    }


    private void addRegularNote(Perfume perfume) {

        System.out.println();
        System.out.println("Regular notes are included.");

        String noteName = chooseOption("Select a regular fragrance note:", REGULAR_NOTES);

        System.out.println("Enter desired quantity (1-5):");
        System.out.println("Extra regular notes are free.");

        int quantity = readInt(1, 5);

        FragranceNote note = new FragranceNote(noteName, "Regular", quantity);
        perfume.addNote(note);
        System.out.println(noteName + " has been added!");
    }



    private void addPremiumNote(Perfume perfume) {

        System.out.println();
        System.out.println("Premium notes cost $5.00 each.");

        System.out.println("Extra quantities cost $2.50 each.");

        String noteName = chooseOption("Select a premium fragrance note:", PREMIUM_NOTES);

        System.out.println("Enter desired quantity (1-5):");

        int quantity = readInt(1, 5);

        FragranceNote note = new FragranceNote(noteName, "Premium", quantity);
        perfume.addNote(note);
        System.out.println(noteName + " has been added!");
    }




    private void removeFragranceNote(Perfume perfume) {

        ArrayList<FragranceNote> notes = perfume.getNotes();

        if (notes.isEmpty()) {

            System.out.println("There are no fragrance notes to remove.");
            return;
        }

        System.out.println();
        System.out.println("Which fragrance note would you like to remove?");

        for (int noteIndex = 0;
             noteIndex < notes.size();
             noteIndex++) {

            System.out.println((noteIndex + 1) + ") " + notes.get(noteIndex));
        }

        System.out.println("0) Cancel");

        int choice = readInt(0, notes.size());

        if (choice == 0) {

            return;
        }

        String removedNote =
                notes.get(choice - 1).getName();

        perfume.removeNote(choice - 1);

        System.out.println(
                removedNote + " has been removed.");
    }



    private void selectConcentration(Perfume perfume) {

        System.out.println();
        System.out.println(
                "====== FRAGRANCE CONCENTRATION ======");

        System.out.println(
                "All concentration options are included.");

        String concentration = chooseOption(
                "Select your fragrance concentration:",
                CONCENTRATIONS);

        perfume.setConcentration(concentration);

        System.out.println(
                "Selected concentration: " + concentration);
    }


    // PERSONALIZED ENGRAVING

    private void personalizePerfume(Perfume perfume) {

        System.out.println();

        System.out.println(
                "========== MAKE IT YOURS ==========");

        System.out.println(
                "Would you like personalized engraving?");

        System.out.println("1) Yes - $5.00");
        System.out.println("0) No");

        int choice = readInt(0, 1);

        if (choice == 1) {

            String engravingText;

            do {

                System.out.print(
                        "Enter your engraving (1-40 characters): ");

                engravingText =
                        scanner.nextLine().trim();

                if (engravingText.isEmpty()
                        || engravingText.length() > 40) {

                    System.out.println(
                            "Please enter a valid engraving.");
                }

            } while (engravingText.isEmpty()
                    || engravingText.length() > 40);

            perfume.setEngraving(engravingText);

            System.out.println(
                    "Your personalized engraving has been added.");
        }
    }




    private void addBodyCare(Order order) {

        System.out.println();

        System.out.println(
                "========== BODY CARE COLLECTION ==========");

        System.out.println("1) Body Oil");
        System.out.println("2) Body Lotion");
        System.out.println("3) Body Wash");
        System.out.println("0) Return to Order");

        int choice = readInt(0, 3);

        switch (choice) {

            case 1:

                addBodyOil(order);

                break;

            case 2:

                addBodyLotion(order);

                break;

            case 3:

                addBodyWash(order);

                break;

            case 0:

                break;
        }
    }




    private void addBodyOil(Order order) {

        System.out.println();

        System.out.println(
                "========== BODY OIL ==========");

        System.out.println("Select size:");

        System.out.println("1) 30 mL - $12.00");
        System.out.println("2) 60 mL - $20.00");
        System.out.println("3) 100 mL - $28.00");

        int choice = readInt(1, 3);

        int size;

        if (choice == 1) {

            size = 30;

        } else if (choice == 2) {

            size = 60;

        } else {

            size = 100;
        }

        String scent = chooseOption(
                "Select a body oil scent:",
                BODY_CARE_SCENTS);

        BodyOil bodyOil = new BodyOil(size, scent);

        confirmProduct(order, bodyOil);
    }


    // ADD BODY LOTION

    private void addBodyLotion(Order order) {

        System.out.println();

        System.out.println(
                "========== BODY LOTION ==========");

        System.out.println("Select size:");

        System.out.println("1) 50 mL - $10.00");
        System.out.println("2) 100 mL - $18.00");
        System.out.println("3) 200 mL - $30.00");

        int choice = readInt(1, 3);

        int size;

        if (choice == 1) {

            size = 50;

        } else if (choice == 2) {

            size = 100;

        } else {

            size = 200;
        }

        String scent = chooseOption(
                "Select a body lotion scent:",
                BODY_CARE_SCENTS);

        BodyLotion bodyLotion =
                new BodyLotion(size, scent);

        confirmProduct(order, bodyLotion);
    }




    private void addBodyWash(Order order) {

        System.out.println();

        System.out.println(
                "========== BODY WASH ==========");

        System.out.println("Select size:");

        System.out.println("1) 100 mL - $12.00");
        System.out.println("2) 200 mL - $20.00");
        System.out.println("3) 300 mL - $28.00");

        int choice = readInt(1, 3);
        int size;

        if (choice == 1) {
            size = 100;

        } else if (choice == 2) {
            size = 200;

        } else {
            size = 300;
        }

        String scent = chooseOption("Select a body wash scent:", BODY_CARE_SCENTS);
        BodyWash bodyWash = new BodyWash(size, scent);
        confirmProduct(order, bodyWash);
    }




    private void addScentedCandle(Order order) {

        System.out.println();
        System.out.println(
                "========== SCENTED CANDLES ==========");

        System.out.println(
                "All scented candles are $25.00.");

        String scent = chooseOption(
                "Select a candle scent:",
                CANDLE_SCENTS);

        ScentedCandle candle =
                new ScentedCandle(scent);

        confirmProduct(order, candle);
    }


    private void confirmProduct(Order order, Product product) {

        System.out.println();
        System.out.println(product);
        System.out.println();

        System.out.println("1) Add to Order");
        System.out.println("0) Cancel");

        int choice = readInt(0, 1);
        if (choice == 1) {

            order.addProduct(product);

            System.out.println(
                    product.getName() + " has been added!");

        } else {

            System.out.println(
                    "Product selection canceled.");
        }
    }


    private boolean checkout(Order order) {

        if (order.isEmpty()) {
            System.out.println("Your order is empty.");
            System.out.println("Please add at least one product.");
            return false;
        }

        System.out.println();
        System.out.println(
                "========== CHECKOUT ==========");

        System.out.println(order.getSummary());

        System.out.println();

        System.out.println("1) Confirm Order");
        System.out.println("0) Cancel Order");

        int choice = readInt(0, 1);

        if (choice == 0) {

            order.clearOrder();

            System.out.println(
                    "Your order has been canceled.");

            return true;
        }

        try {

            String receiptPath = receiptManager.saveReceipt(order);

            System.out.println();
            System.out.println("Order successfully completed!");

            System.out.println("Receipt saved to: " + receiptPath);
            System.out.println("Thank you for shopping with Note to Self!");

            order.clearOrder();
            return true;

        } catch (IOException exception) {

            System.out.println("Unable to save your receipt.");
            System.out.println(exception.getMessage());
            System.out.println("Please retry checkout.");
            return false;
        }
    }

    private String chooseOption(String message, String[] options) {

        System.out.println();
        System.out.println(message);

        for (int optionIndex = 0; optionIndex < options.length; optionIndex++) {
            System.out.println((optionIndex + 1) + ") " + options[optionIndex]);
        }

        int choice = readInt(1, options.length);
        return options[choice - 1];
    }



    private int readInt(int minimum, int maximum) {
        while (true) {

            System.out.print("Enter your selection: ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= minimum
                        && choice <= maximum) {
                    return choice;
                }

                System.out.println(
                        "Please enter a number between " + minimum + " and " + maximum + ".");

            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}