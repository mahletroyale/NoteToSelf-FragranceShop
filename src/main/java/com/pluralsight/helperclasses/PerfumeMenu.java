package com.pluralsight.helperclasses;

import com.pluralsight.products.FragranceNote;
import com.pluralsight.products.Perfume;
import com.pluralsight.products.SignaturePerfume;

import java.util.ArrayList;

public class PerfumeMenu {

    private InputHelper inputHelper;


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


    private static final String[] SIGNATURE_PERFUMES = {

            "Over My Dead Body",
            "All Love",
            "Mob Ties",
            "Dreams and Nightmares"
    };




    public PerfumeMenu(InputHelper inputHelper) {
        this.inputHelper = inputHelper;
    }



    public Perfume selectPerfume() {

        System.out.println();
        System.out.println("========== THE FRAGRANCE BAR ==========");
        System.out.println("1) Create Custom Perfume");
        System.out.println("2) Shop Signature Perfumes");
        System.out.println("0) Return to Order");

        int choice = inputHelper.readInt(0, 2);
        if (choice == 0) {
            return null;
        }

        Perfume perfume;
        if (choice == 1) {
            perfume = createCustomPerfume();

        } else {
            perfume = selectSignaturePerfume();
        }

        if (!customizeFragranceNotes(perfume)) {
            return null;
        }
        selectConcentration(perfume);

        personalizePerfume(perfume);
        System.out.println();
        System.out.println("========== YOUR CREATION ==========");
        return perfume;
    }

    private Perfume createCustomPerfume() {

        System.out.println();

        System.out.println("====== CREATE YOUR SIGNATURE SCENT ======");

        System.out.println();
        System.out.println("1) Floral");
        System.out.println("   Soft, romantic and flower-inspired.");

        System.out.println();
        System.out.println("2) Woody");
        System.out.println("   Warm, earthy and sophisticated.");

        System.out.println();

        System.out.println("3) Gourmand");
        System.out.println("   Sweet, comforting and dessert-inspired.");

        System.out.println();

        System.out.println("4) Fresh");
        System.out.println("   Clean, bright and refreshing.");

        System.out.println();

        int familyChoice = inputHelper.readChoice(FRAGRANCE_FAMILIES);
        String fragranceFamily = FRAGRANCE_FAMILIES[familyChoice - 1];
        int size = selectPerfumeSize();
        return new Perfume(size, fragranceFamily);
    }


    private int selectPerfumeSize() {

        System.out.println();

        System.out.println("Select your perfume size:");

        System.out.println("1) The Mini - 30 mL - $30.00");

        System.out.println("2) The Signature - 50 mL - $50.00");

        System.out.println("3) The Statement - 100 mL - $80.00");

        String[] sizeOptions = {

                "The Mini",
                "The Signature",
                "The Statement"
        };

        String[] alternativeNames = {

                "30 mL",
                "50 mL",
                "100 mL"
        };

        int choice = inputHelper.readChoice(sizeOptions, alternativeNames);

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
        System.out.println("========== SIGNATURE COLLECTION ==========");

        System.out.println();

        System.out.println("1) Over My Dead Body - Woody");

        System.out.println("   Oud, Saffron, Sandalwood");

        System.out.println("   Bold, warm and mysterious.");

        System.out.println("   Premium notes: +$15.00");

        System.out.println();

        System.out.println("2) All Love - Gourmand");

        System.out.println("   Vanilla, Coconut, Sandalwood");

        System.out.println("   Sweet, creamy and comforting.");

        System.out.println("   Premium notes: +$5.00");

        System.out.println();

        System.out.println("3) Mob Ties - Floral");

        System.out.println("   Rose, Jasmine absolute, Pear");

        System.out.println("   Elegant, romantic and sophisticated.");

        System.out.println("   Premium notes: +$5.00");

        System.out.println();

        System.out.println("4) Dreams and Nightmares - Fresh");

        System.out.println("   Bergamot, Lavender, Pear");

        System.out.println("   Refreshing, bright and uplifting.");

        System.out.println("   Additional note cost: $0.00");

        System.out.println();

        int choice = inputHelper.readChoice(SIGNATURE_PERFUMES);

        int size = selectPerfumeSize();

        switch (choice) {
            case 1:

                return new SignaturePerfume("Over My Dead Body", size, "Woody");

            case 2:

                return new SignaturePerfume("All Love", size, "Gourmand");
            case 3:

                return new SignaturePerfume("Mob Ties", size, "Floral");

            default:

                return new SignaturePerfume("Dreams and Nightmares", size, "Fresh");
        }
    }




    private boolean customizeFragranceNotes(Perfume perfume) {

        while (true) {
            System.out.println();
            System.out.println("========== FRAGRANCE NOTES ==========");

            displayCurrentNotes(perfume);
            System.out.println();
            System.out.println("1) Add Regular Fragrance Note");
            System.out.println("2) Add Premium Fragrance Note");

            if (!perfume.getNotes().isEmpty()) {
                System.out.println("3) Remove Fragrance Note");
            }
            System.out.println("0) Finish Customizing Notes");
            System.out.println("9) Return to Main Menu");

            int choice = inputHelper.readInt(0, 9);
            switch (choice) {

                case 1:
                    addRegularNote(perfume);
                    break;

                case 2:
                    addPremiumNote(perfume);
                    break;

                case 3:
                    if (!perfume.getNotes().isEmpty()) {
                        removeFragranceNote(perfume);
                    } else {
                        System.out.println("There are no notes to remove.");
                    }
                    break;

                case 0:
                    if (perfume.getNotes().isEmpty()) {
                        System.out.println("Please add at least one fragrance note.");
                        break;
                    }

                    return true;

                case 9:
                    System.out.println("Perfume customization canceled.");
                    return false;

                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }
    }


    private void displayCurrentNotes(Perfume perfume) {

        ArrayList<FragranceNote> notes = perfume.getNotes();

        if (!notes.isEmpty()) {

            System.out.println("Current fragrance notes:");

            for (FragranceNote note : notes) {
                System.out.println("- " + note);
            }

            System.out.println();
        }

        System.out.println("Current perfume price: $" + perfume.getPrice().setScale(2));
    }


    private void addRegularNote(Perfume perfume) {

        System.out.println();
        System.out.println("Regular fragrance notes are included.");

        String noteName = inputHelper.chooseOption("Select a regular fragrance note:", REGULAR_NOTES);

        System.out.println();
        System.out.println("How prominent would you like " + noteName + " to be in your fragrance?");
        System.out.println("1) Subtle");
        System.out.println("2) Mild");
        System.out.println("3) Balanced");
        System.out.println("4) Pronounced");
        System.out.println("5) Dominant");

        System.out.println();
        System.out.println("All levels are included at no additional cost.");
        System.out.println("This applies to a single perfume bottle.");

        String[] intensityOptions = {
                "Subtle",
                "Mild",
                "Balanced",
                "Pronounced",
                "Dominant"
        };

        int quantity = inputHelper.readChoice(intensityOptions);

        FragranceNote note = new FragranceNote(noteName, "Regular", quantity);
        perfume.addNote(note);
        System.out.println(noteName + " has been added at level " + quantity + "!");
    }

    private void addPremiumNote(Perfume perfume) {

        System.out.println();
        System.out.println("Premium fragrance notes start at $5.00.");
        System.out.println("Each additional portion costs $2.50.");

        String noteName = inputHelper.chooseOption("Select a premium fragrance note:", PREMIUM_NOTES);

        System.out.println();
        System.out.println("Selected fragrance note: " + noteName);

        System.out.println();
        System.out.println("How prominent would you like " + noteName + " to be in your fragrance?");

        System.out.println("1) Subtle - $5.00");
        System.out.println("2) Mild - $7.50");
        System.out.println("3) Balanced - $10.00");
        System.out.println("4) Pronounced - $12.50");
        System.out.println("5) Dominant - $15.00");
        System.out.println();
        System.out.println("This applies to a single perfume bottle.");

        String[] intensityOptions = {
                "Subtle",
                "Mild",
                "Balanced",
                "Pronounced",
                "Dominant"
        };

        int quantity = inputHelper.readChoice(intensityOptions);

        FragranceNote note = new FragranceNote(
                noteName,
                "Premium",
                quantity);

        perfume.addNote(note);

        System.out.println(noteName
                + " has been added at level "
                + quantity + "!");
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

        while (true) {

            String input = inputHelper.readLine("Enter your selection:  ");

            if (input.equals("0") || input.equalsIgnoreCase("Cancel")) {
                return;
            }

            for (int noteIndex = 0;
                 noteIndex < notes.size();
                 noteIndex++) {

                FragranceNote note = notes.get(noteIndex);

                if (input.equalsIgnoreCase(note.getName())
                        || input.equals(String.valueOf(noteIndex + 1))) {

                    perfume.removeNote(noteIndex);

                    System.out.println(note.getName() + " has been removed.");

                    return;
                }
            }

            System.out.println(
                    "Invalid selection. Please try again.");
        }
    }


    private void selectConcentration(Perfume perfume) {

        System.out.println();

        System.out.println("====== CHOOSE YOUR FRAGRANCE STRENGTH ======");

        System.out.println();

        System.out.println("How strong and long-lasting would you");

        System.out.println("like your perfume to be?");

        System.out.println();

        System.out.println("1) Light - Eau de Cologne");

        System.out.println("   Subtle, light and refreshing.");

        System.out.println();

        System.out.println("2) Moderate - Eau de Toilette");

        System.out.println("   A balanced fragrance for everyday wear.");

        System.out.println();

        System.out.println("3) Strong - Eau de Parfum");

        System.out.println("   Rich, noticeable and generally longer-lasting.");

        System.out.println();

        System.out.println("4) Intense - Parfum");

        System.out.println("   Highly concentrated for a richer scent.");

        System.out.println();

        System.out.println("5) I'm not sure - Recommend one for me");

        System.out.println();

        System.out.println("All concentration options are included.");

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

        int choice = inputHelper.readChoice(
                strengthOptions,
                concentrationNames);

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

                System.out.println("We recommend Eau de Parfum!");

                System.out.println("It offers a balance between richness");

                System.out.println("and fragrance longevity.");

                break;
        }

        perfume.setConcentration(concentration);

        System.out.println();

        System.out.println(
                "Selected concentration: " + concentration);
    }



    private void personalizePerfume(Perfume perfume) {

        System.out.println();

        System.out.println("========== MAKE IT YOURS ==========");

        System.out.println();

        System.out.println("Make your fragrance truly yours.");

        System.out.println("Engrave your name, initials, a meaningful date,");

        System.out.println("or a personal message onto your perfume bottle.");

        System.out.println();

        System.out.println("1) Yes - $5.00");
        System.out.println("0) No");

        int choice = inputHelper.readInt(0, 1);

        if (choice == 1) {

            String engravingText = inputHelper.readText("Enter your name or message (1-40 characters): ", 1, 40);

            perfume.setEngraving(engravingText);

            System.out.println();

            System.out.println("Your bottle will be engraved with:");

            System.out.println("\"" + engravingText + "\"");

            System.out.println();

            System.out.println("Your personalized engraving has been added.");
        }
    }
}