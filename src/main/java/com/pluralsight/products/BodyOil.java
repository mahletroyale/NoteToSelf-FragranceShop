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

    public static class Perfume extends Product {

        private int size;
        private String fragranceFamily;
        private String concentration;
        private boolean engraved;
        private String engravingText;
        private ArrayList<FragranceNote> notes;

        // Constructor for custom perfume
        public Perfume(int size, String fragranceFamily) {
            this("Custom products.BodyOil.Perfume", size, fragranceFamily);
        }

        // Constructor for named perfumes
        public Perfume(String name, int size, String fragranceFamily) {

            super(name);
            setSize(size);

            this.fragranceFamily = fragranceFamily;
            this.concentration = "Eau de Parfum";
            this.engraved = false;
            this.engravingText = "";
            this.notes = new ArrayList<>();
        }

        public int getSize() {

            return size;
        }

        public String getFragranceFamily() {

            return fragranceFamily;
        }

        public String getConcentration() {

            return concentration;
        }

        public boolean isEngraved() {

            return engraved;
        }

        public String getEngravingText() {

            return engravingText;
        }

        public ArrayList<FragranceNote> getNotes() {

            return new ArrayList<>(notes);
        }

        public void setSize(int size) {

            if (size != 30 && size != 50 && size != 100) {

                throw new IllegalArgumentException(
                        "Invalid perfume size.");
            }

            this.size = size;
        }

        public void setFragranceFamily(String fragranceFamily) {

            this.fragranceFamily = fragranceFamily;
        }

        public void setConcentration(String concentration) {

            this.concentration = concentration;
        }

        public void setEngraving(String engravingText) {

            this.engravingText = engravingText.trim();

            this.engraved = !this.engravingText.isEmpty();
        }

        public void addNote(FragranceNote newNote) {

            for (FragranceNote existingNote : notes) {

                if (existingNote.getName().equalsIgnoreCase(newNote.getName())
                        && existingNote.getType().equalsIgnoreCase(newNote.getType())) {

                    int newQuantity = existingNote.getQuantity() + newNote.getQuantity();
                    existingNote.setQuantity(newQuantity);

                    return;
                }
            }

            notes.add(newNote);
        }

        public void removeNote(int noteIndex) {

            if (noteIndex >= 0 && noteIndex < notes.size()) {

                notes.remove(noteIndex);
            }
        }

        // Calculates perfume prices based on size

        public BigDecimal getBasePrice() {

            if (size == 30) {

                return new BigDecimal("30.00");

            } else if (size == 50) {

                return new BigDecimal("50.00");

            } else {

                return new BigDecimal("80.00");
            }
        }

        // Calculates total fragrance note price

        public BigDecimal getNotesPrice() {

            BigDecimal notesTotal = BigDecimal.ZERO;
            for (FragranceNote note : notes) {
                notesTotal = notesTotal.add(note.getPrice());
            }
            return notesTotal;
        }

        // Calculates the final price of the perfume

        @Override
        public BigDecimal getPrice() {

            BigDecimal total = getBasePrice();
            total = total.add(getNotesPrice());
            if (engraved) {
                total = total.add(new BigDecimal("5.00"));
            }
            return total;
        }

        @Override
        public String getDetails() {

            StringBuilder details = new StringBuilder();

            details.append(getName()).append("\n");

            details.append("Size: ").append(size).append(" mL\n");

            details.append("Fragrance family: ").append(fragranceFamily).append("\n");

            details.append("Concentration: ").append(concentration).append("\n");

            details.append("Base price: $").append(getBasePrice()).append("\n");

            details.append("Fragrance notes:\n");

            if (notes.isEmpty()) {
                details.append("  No additional notes\n");

            } else {

                for (FragranceNote note : notes) {
                    details.append("  - ").append(note).append("\n");
                }
            }

            if (engraved) {
                details.append("Engraving: ").append(engravingText).append(" (+$5.00)\n");

            } else {
                details.append("Engraving: No\n");
            }
            return details.toString();
        }

        @Override
        public String toString() {
            return getDetails() + "products.BodyOil.Perfume total: $" + getPrice().setScale(2);
        }
    }
}