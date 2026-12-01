package com.pluralsight.products;

public class SignaturePerfume extends BodyOil.Perfume {
    public SignaturePerfume(String name, int size, String fragranceFamily) {
        super(name, size, fragranceFamily);
        addPresetNotes();
    }

    private void addPresetNotes() {

        switch (getName()) {
            case "Over My Dead Body":
                addNote(new FragranceNote("Oud", "Premium"));
                addNote(new FragranceNote("Saffron", "Premium"));
                addNote(new FragranceNote("Sandalwood", "Premium"));
                break;

            case "All Love":
                addNote(new FragranceNote("Vanilla", "Regular"));
                addNote(new FragranceNote("Coconut", "Regular"));
                addNote(new FragranceNote("Sandalwood", "Premium"));
                break;

            case "Mob Ties":
                addNote(new FragranceNote("Rose", "Regular"));
                addNote(new FragranceNote("Jasmine absolute", "Premium"));
                addNote(new FragranceNote("Pear", "Regular"));
                break;

            case "Dreams and Nightmares":
                addNote(new FragranceNote("Bergamot", "Regular"));
                addNote(new FragranceNote("Lavender", "Regular"));
                addNote(new FragranceNote("Pear", "Regular"));
                break;

            default:
                throw new IllegalArgumentException("Unknown signature perfume.");
        }
    }
}