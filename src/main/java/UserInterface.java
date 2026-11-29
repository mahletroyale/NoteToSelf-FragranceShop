import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);

    private Receipt receiptManager =
            new Receipt();


    // REGULAR FRAGRANCE NOTES

    private static final String[] REGULAR_NOTES = {
            "Vanilla",
            "Rose",
            "Lavender",
            "Bergamot",
            "Pear",
            "Coconut"
    };


    // PREMIUM FRAGRANCE NOTES

    private static final String[] PREMIUM_NOTES = {
            "Oud",
            "Saffron",
            "Sandalwood",
            "Jasmine absolute"
    };


    // FRAGRANCE FAMILIES

    private static final String[] FRAGRANCE_FAMILIES = {
            "Floral",
            "Woody",
            "Gourmand",
            "Fresh"
    };


    // SIGNATURE PERFUMES

    private static final String[] SIGNATURE_PERFUMES = {
            "Over My Dead Body",
            "All Love",
            "Mob Ties",
            "Dreams and Nightmares"
    };


    // BODY CARE SCENTS

    private static final String[] BODY_CARE_SCENTS = {
            "Vanilla",
            "Rose",
            "Sandalwood",
            "Lavender",
            "Amber"
    };


    // CANDLE SCENTS

    private static final String[] CANDLE_SCENTS = {
            "Vanilla Dream",
            "Amber Nights",
            "Rose Garden",
            "Sunday Morning"
    };


    // =========================================
    // HOME SCREEN
    // =========================================

    public void displayHomeScreen() {

        boolean running = true;

        while (running) {

            System.out.println();

            System.out.println(
                    "========================================");

            System.out.println(
                    "          N O T E  T O  S E L F");

            System.out.println(
                    "Because no one should smell exactly like you.");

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

                    System.out.println(
                            "Thank you for visiting Note to Self!");

                    running = false;

                    break;
            }
        }

        scanner.close();
    }


    // =========================================
    // ORDER SCREEN
    // =========================================

    public void displayOrderScreen(Order order) {

        boolean ordering = true;

        while (ordering) {

            System.out.println();

            // Only display the order summary
            // when products have been added

            if (!order.isEmpty()) {

                System.out.println(
                        "========== YOUR ORDER ==========");

                System.out.println(order.getSummary());

                System.out.println();
            }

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


    // =========================================
    // ADD PERFUME
    // =========================================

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

        // Customize fragrance notes

        customizeFragranceNotes(perfume);

        // Select fragrance strength

        selectConcentration(perfume);

        // Personalize perfume bottle

        personalizePerfume(perfume);

        // Review completed perfume

        System.out.println();

        System.out.println(
                "========== YOUR CREATION ==========");

        confirmProduct(order, perfume);
    }


    // =========================================
    // CREATE CUSTOM PERFUME
    // =========================================

    private Perfume createCustomPerfume() {

        System.out.println();

        System.out.println(
                "====== CREATE YOUR SIGNATURE SCENT ======");

        System.out.println();

        System.out.println("Choose your fragrance family:");

        System.out.println();

        System.out.println("1) Floral");
        System.out.println(
                "   Soft, romantic and flower-inspired.");

        System.out.println();

        System.out.println("2) Woody");
        System.out.println(
                "   Warm, earthy and sophisticated.");

        System.out.println();

        System.out.println("3) Gourmand");
        System.out.println(
                "   Sweet, comforting and dessert-inspired.");

        System.out.println();

        System.out.println("4) Fresh");
        System.out.println(
                "   Clean, bright and refreshing.");

        System.out.println();

        int familyChoice = readChoice(FRAGRANCE_FAMILIES);

        String fragranceFamily =
                FRAGRANCE_FAMILIES[familyChoice - 1];

        int size = selectPerfumeSize();

        return new Perfume(size, fragranceFamily);
    }


    // =========================================
    // SELECT PERFUME SIZE
    // =========================================

    private int selectPerfumeSize() {

        System.out.println();

        System.out.println("Select your perfume size:");

        System.out.println(
                "1) The Mini - 30 mL - $30.00");

        System.out.println(
                "2) The Signature - 50 mL - $50.00");

        System.out.println(
                "3) The Statement - 100 mL - $80.00");

        String[] sizeOptions = {
                "The Mini",
                "The Signature",
                "The Statement"
        };

        int choice = readChoice(sizeOptions);

        if (choice == 1) {

            return 30;

        } else if (choice == 2) {

            return 50;

        } else {

            return 100;
        }
    }


    // =========================================
    // SIGNATURE PERFUME SELECTION
    // =========================================

    private Perfume selectSignaturePerfume() {

        System.out.println();

        System.out.println(
                "========== SIGNATURE COLLECTION ==========");

        System.out.println();

        System.out.println(
                "1) Over My Dead Body - Woody");

        System.out.println(
                "   Oud, Saffron, Sandalwood");

        System.out.println(
                "   Bold, warm and mysterious.");

        System.out.println(
                "   Premium notes: +$15.00");

        System.out.println();

        System.out.println(
                "2) All Love - Gourmand");

        System.out.println(
                "   Vanilla, Coconut, Sandalwood");

        System.out.println(
                "   Sweet, creamy and comforting.");

        System.out.println(
                "   Premium notes: +$5.00");

        System.out.println();

        System.out.println(
                "3) Mob Ties - Floral");

        System.out.println(
                "   Rose, Jasmine absolute, Pear");

        System.out.println(
                "   Elegant, romantic and sophisticated.");

        System.out.println(
                "   Premium notes: +$5.00");

        System.out.println();

        System.out.println(
                "4) Dreams and Nightmares - Fresh");

        System.out.println(
                "   Bergamot, Lavender, Pear");

        System.out.println(
                "   Refreshing, bright and uplifting.");

        System.out.println(
                "   Additional note cost: $0.00");

        System.out.println();

        int choice = readChoice(SIGNATURE_PERFUMES);

        int size = selectPerfumeSize();

        switch (choice) {

            case 1:

                return new SignaturePerfume(
                        "Over My Dead Body",
                        size,
                        "Woody");

            case 2:

                return new SignaturePerfume(
                        "All Love",
                        size,
                        "Gourmand");

            case 3:

                return new SignaturePerfume(
                        "Mob Ties",
                        size,
                        "Floral");

            default:

                return new SignaturePerfume(
                        "Dreams and Nightmares",
                        size,
                        "Fresh");
        }
    }


    // =========================================
    // CUSTOMIZE FRAGRANCE NOTES
    // =========================================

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


    // =========================================
    // DISPLAY CURRENT FRAGRANCE NOTES
    // =========================================

    private void displayCurrentNotes(Perfume perfume) {

        ArrayList<FragranceNote> notes =
                perfume.getNotes();

        if (!notes.isEmpty()) {

            System.out.println("Current fragrance notes:");

            for (FragranceNote note : notes) {

                System.out.println("- " + note);
            }

            System.out.println();
        }

        System.out.println(
                "Current perfume price: $"
                        + perfume.getPrice().setScale(2));
    }


    // =========================================
    // ADD REGULAR FRAGRANCE NOTE
    // =========================================

    private void addRegularNote(Perfume perfume) {

        System.out.println();

        System.out.println(
                "Regular fragrance notes are included.");

        String noteName = chooseOption(
                "Select a regular fragrance note:",
                REGULAR_NOTES);

        System.out.println();

        System.out.println(
                "Enter desired quantity (1-5):");

        System.out.println(
                "Extra regular notes are free.");

        int quantity = readInt(1, 5);

        FragranceNote note = new FragranceNote(
                noteName,
                "Regular",
                quantity);

        perfume.addNote(note);

        System.out.println(
                noteName + " has been added!");
    }


    // =========================================
    // ADD PREMIUM FRAGRANCE NOTE
    // =========================================

    private void addPremiumNote(Perfume perfume) {

        System.out.println();

        System.out.println(
                "Premium fragrance notes cost $5.00 each.");

        System.out.println(
                "Extra quantities cost $2.50 each.");

        String noteName = chooseOption(
                "Select a premium fragrance note:",
                PREMIUM_NOTES);

        System.out.println();

        System.out.println(
                "Enter desired quantity (1-5):");

        int quantity = readInt(1, 5);

        FragranceNote note = new FragranceNote(
                noteName,
                "Premium",
                quantity);

        perfume.addNote(note);

        System.out.println(
                noteName + " has been added!");
    }


    // =========================================
    // REMOVE FRAGRANCE NOTE
    // =========================================

    private void removeFragranceNote(Perfume perfume) {

        ArrayList<FragranceNote> notes =
                perfume.getNotes();

        if (notes.isEmpty()) {

            System.out.println(
                    "There are no fragrance notes to remove.");

            return;
        }

        System.out.println();

        System.out.println(
                "Which fragrance note would you like to remove?");

        for (int noteIndex = 0;
             noteIndex < notes.size();
             noteIndex++) {

            System.out.println(
                    (noteIndex + 1)
                            + ") "
                            + notes.get(noteIndex));
        }

        System.out.println("0) Cancel");

        while (true) {

            System.out.print(
                    "Enter your selection (name or number): ");

            String input = scanner.nextLine().trim();

            if (input.equals("0")
                    || input.equalsIgnoreCase("Cancel")) {

                return;
            }

            for (int noteIndex = 0;
                 noteIndex < notes.size();
                 noteIndex++) {

                FragranceNote note = notes.get(noteIndex);

                if (input.equalsIgnoreCase(note.getName())
                        || input.equals(
                        String.valueOf(noteIndex + 1))) {

                    perfume.removeNote(noteIndex);

                    System.out.println(
                            note.getName() + " has been removed.");

                    return;
                }
            }

            System.out.println(
                    "Invalid selection. Please try again.");
        }
    }


    // =========================================
    // SELECT FRAGRANCE CONCENTRATION
    // =========================================

    private void selectConcentration(Perfume perfume) {

        System.out.println();

        System.out.println(
                "====== CHOOSE YOUR FRAGRANCE STRENGTH ======");

        System.out.println();

        System.out.println(
                "How strong and long-lasting would you");

        System.out.println(
                "like your perfume to be?");

        System.out.println();

        System.out.println(
                "1) Light - Eau de Cologne");

        System.out.println(
                "   Subtle, light and refreshing.");

        System.out.println();

        System.out.println(
                "2) Moderate - Eau de Toilette");

        System.out.println(
                "   A balanced fragrance for everyday wear.");

        System.out.println();

        System.out.println(
                "3) Strong - Eau de Parfum");

        System.out.println(
                "   Rich, noticeable and generally longer-lasting.");

        System.out.println();

        System.out.println(
                "4) Intense - Parfum");

        System.out.println(
                "   Highly concentrated for a richer scent.");

        System.out.println();

        System.out.println(
                "5) I'm not sure - Recommend one for me");

        System.out.println();

        System.out.println(
                "All concentration options are included.");

        String[] strengthOptions = {
                "Light",
                "Moderate",
                "Strong",
                "Intense",
                "I'm not sure"
        };

        String[] concentrationNames = {
                "Eau de Cologne",
                "Eau de Toilette",
                "Eau de Parfum",
                "Parfum",
                "Recommend"
        };

        int choice = readChoice(
                strengthOptions, concentrationNames);

        String concentration;

        switch (choice) {

            case 1:

                concentration = "Eau de Cologne";

                break;

            case 2:

                concentration = "Eau de Toilette";

                break;

            case 3:

                concentration = "Eau de Parfum";

                break;

            case 4:

                concentration = "Parfum";

                break;

            default:

                concentration = "Eau de Parfum";

                System.out.println();

                System.out.println(
                        "We recommend Eau de Parfum!");

                System.out.println(
                        "It offers a balance between richness");

                System.out.println(
                        "and fragrance longevity.");

                break;
        }

        perfume.setConcentration(concentration);

        System.out.println();

        System.out.println(
                "Selected concentration: " + concentration);
    }


    // =========================================
    // PERSONALIZED ENGRAVING
    // =========================================

    private void personalizePerfume(Perfume perfume) {

        System.out.println();

        System.out.println(
                "========== MAKE IT YOURS ==========");

        System.out.println();

        System.out.println(
                "Make your fragrance truly yours.");

        System.out.println(
                "Engrave your name, initials, a meaningful date,");

        System.out.println(
                "or a personal message onto your perfume bottle.");

        System.out.println();

        System.out.println("1) Yes - $5.00");
        System.out.println("0) No");

        int choice = readInt(0, 1);

        if (choice == 1) {

            String engravingText;

            do {

                System.out.print(
                        "Enter your name or message (1-40 characters): ");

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

            System.out.println();

            System.out.println(
                    "Your bottle will be engraved with:");

            System.out.println(
                    "\"" + engravingText + "\"");

            System.out.println();

            System.out.println(
                    "Your personalized engraving has been added.");
        }
    }


    // =========================================
    // BODY CARE MENU
    // =========================================

    private void addBodyCare(Order order) {

        System.out.println();

        System.out.println(
                "========== BODY CARE COLLECTION ==========");

        System.out.println();

        System.out.println(
                "Complete your fragrance experience.");

        System.out.println();

        System.out.println("1) Body Oil");
        System.out.println("2) Body Lotion");
        System.out.println("3) Body Wash");
        System.out.println("0) Return to Order");

        while (true) {

            System.out.print(
                    "Enter your selection (name or number): ");

            String input = scanner.nextLine().trim();

            if (input.equals("1")
                    || input.equalsIgnoreCase("Body Oil")) {

                addBodyOil(order);

                return;

            } else if (input.equals("2")
                    || input.equalsIgnoreCase("Body Lotion")) {

                addBodyLotion(order);

                return;

            } else if (input.equals("3")
                    || input.equalsIgnoreCase("Body Wash")) {

                addBodyWash(order);

                return;

            } else if (input.equals("0")
                    || input.equalsIgnoreCase("Return to Order")) {

                return;

            } else {

                System.out.println(
                        "Invalid selection. Please try again.");
            }
        }
    }


    // =========================================
    // ADD BODY OIL
    // =========================================

    private void addBodyOil(Order order) {

        System.out.println();

        System.out.println(
                "========== BODY OIL ==========");

        System.out.println(
                "Layer your fragrance with a scented body oil.");

        System.out.println();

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


    // =========================================
    // ADD BODY LOTION
    // =========================================

    private void addBodyLotion(Order order) {

        System.out.println();

        System.out.println(
                "========== BODY LOTION ==========");

        System.out.println(
                "Moisturize your skin with a complementary scent.");

        System.out.println();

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


    // =========================================
    // ADD BODY WASH
    // =========================================

    private void addBodyWash(Order order) {

        System.out.println();

        System.out.println(
                "========== BODY WASH ==========");

        System.out.println(
                "Begin your fragrance routine in the shower.");

        System.out.println();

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

        String scent = chooseOption(
                "Select a body wash scent:",
                BODY_CARE_SCENTS);

        BodyWash bodyWash =
                new BodyWash(size, scent);

        confirmProduct(order, bodyWash);
    }


    // =========================================
    // ADD SCENTED CANDLE
    // =========================================

    private void addScentedCandle(Order order) {

        System.out.println();

        System.out.println(
                "========== SCENTED CANDLES ==========");

        System.out.println();

        System.out.println(
                "Bring your favorite fragrance into your home.");

        System.out.println(
                "All scented candles are $25.00.");

        String scent = chooseOption(
                "Select a candle scent:",
                CANDLE_SCENTS);

        ScentedCandle candle =
                new ScentedCandle(scent);

        confirmProduct(order, candle);
    }


    // =========================================
    // CONFIRM PRODUCT
    // =========================================

    private void confirmProduct(Order order,
                                Product product) {

        System.out.println();

        System.out.println(product);

        System.out.println();

        System.out.println("1) Add to Order");
        System.out.println("0) Cancel");

        int choice = readInt(0, 1);

        if (choice == 1) {

            order.addProduct(product);

            System.out.println();

            System.out.println(
                    product.getName() + " has been added!");

        } else {

            System.out.println(
                    "Product selection canceled.");
        }
    }


    // =========================================
    // CHECKOUT SCREEN
    // =========================================

    private boolean checkout(Order order) {

        if (order.isEmpty()) {

            System.out.println();

            System.out.println(
                    "Please add at least one product before checkout.");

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

            String receiptPath =
                    receiptManager.saveReceipt(order);

            System.out.println();

            System.out.println(
                    "Order successfully completed!");

            System.out.println(
                    "Receipt saved to: " + receiptPath);

            System.out.println();

            System.out.println(
                    "Thank you for shopping with Note to Self!");

            System.out.println(
                    "Your scent. Your story. Your signature.");

            order.clearOrder();

            return true;

        } catch (IOException exception) {

            System.out.println(
                    "Unable to save your receipt.");

            System.out.println(
                    exception.getMessage());

            System.out.println(
                    "Please retry checkout.");

            return false;
        }
    }


    // =========================================
    // REUSABLE OPTION MENU
    // =========================================

    private String chooseOption(String message,
                                String[] options) {

        System.out.println();

        System.out.println(message);

        for (int optionIndex = 0;
             optionIndex < options.length;
             optionIndex++) {

            System.out.println(
                    (optionIndex + 1)
                            + ") "
                            + options[optionIndex]);
        }

        int choice = readChoice(options);

        return options[choice - 1];
    }


    // =========================================
    // ACCEPT NAME OR NUMBER
    // =========================================

    private int readChoice(String[] options) {

        while (true) {

            System.out.print(
                    "Enter your selection (name or number): ");

            String input = scanner.nextLine().trim();

            for (int optionIndex = 0;
                 optionIndex < options.length;
                 optionIndex++) {

                if (input.equalsIgnoreCase(options[optionIndex])
                        || input.equals(
                        String.valueOf(optionIndex + 1))) {

                    return optionIndex + 1;
                }
            }

            System.out.println(
                    "Invalid selection. Enter a valid name or number.");
        }
    }


    // =========================================
    // ACCEPT ALTERNATIVE OPTION NAMES
    // =========================================

    private int readChoice(String[] options,
                           String[] alternativeNames) {

        while (true) {

            System.out.print(
                    "Enter your selection (name or number): ");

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

            System.out.println(
                    "Invalid selection. Enter a valid name or number.");
        }
    }


    // =========================================
    // NUMERIC INPUT VALIDATION
    // =========================================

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
                        "Please enter a number between "
                                + minimum
                                + " and "
                                + maximum + ".");

            } catch (NumberFormatException exception) {

                System.out.println(
                        "Invalid input. Please enter a number.");
            }
        }
    }
}