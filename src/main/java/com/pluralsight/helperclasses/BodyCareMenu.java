package com.pluralsight.helperclasses;
import com.pluralsight.products.BodyLotion;
import com.pluralsight.products.BodyOil;
import com.pluralsight.products.Product;
import com.pluralsight.products.ScentedCandle;

public class BodyCareMenu {

    private InputHelper inputHelper;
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

    public BodyCareMenu(InputHelper inputHelper) {

        this.inputHelper = inputHelper;
    }

    public Product selectBodyCare() {

        System.out.println();

        System.out.println("========== BODY CARE COLLECTION ==========");

        System.out.println();

        System.out.println("Complete your fragrance experience.");

        System.out.println();

        System.out.println("1) Body Oil");
        System.out.println("2) Body Lotion");
        System.out.println("3) Body Wash");
        System.out.println("0) Return to com.pluralsight.Order");

        while (true) {

            String input = inputHelper.readLine(
                    "Enter your selection (name or number): ");

            if (input.equals("1")
                    || input.equalsIgnoreCase("Body Oil")) {

                return selectBodyOil();

            } else if (input.equals("2")
                    || input.equalsIgnoreCase("Body Lotion")) {

                return selectBodyLotion();

            } else if (input.equals("3")
                    || input.equalsIgnoreCase("Body Wash")) {

                return selectBodyWash();

            } else if (input.equals("0")
                    || input.equalsIgnoreCase("Return to com.pluralsight.Order")) {

                return null;

            } else {

                System.out.println("Invalid selection. Please try again.");
            }
        }
    }



    private BodyOil selectBodyOil() {

        System.out.println();
        System.out.println("========== BODY OIL ==========");
        System.out.println("Layer your fragrance with a scented body oil.");

        int[] sizes = {30, 60, 100};
        String[] prices = {

                "12.00",
                "20.00",
                "28.00"
        };

        int size = selectSize(sizes, prices);

        String scent = inputHelper.chooseOption("Select a body oil scent:", BODY_CARE_SCENTS);

        return new BodyOil(size, scent);
    }


    private BodyLotion selectBodyLotion() {

        System.out.println();
        System.out.println("========== BODY LOTION ==========");
        System.out.println("Moisturize your skin with a complementary scent.");

        int[] sizes = {50, 100, 200};

        String[] prices = {

                "10.00",
                "18.00",
                "30.00"
        };

        int size = selectSize(sizes, prices);

        String scent = inputHelper.chooseOption("Select a body lotion scent:", BODY_CARE_SCENTS);

        return new BodyLotion(size, scent);
    }




    private BodyOil.BodyWash selectBodyWash() {

        System.out.println();

        System.out.println("========== BODY WASH ==========");

        System.out.println("Begin your fragrance routine in the shower.");

        int[] sizes = {100, 200, 300};

        String[] prices = {

                "12.00",
                "20.00",
                "28.00"
        };

        int size = selectSize(sizes, prices);
        String scent = inputHelper.chooseOption("Select a body wash scent:", BODY_CARE_SCENTS);
        return new BodyOil.BodyWash(size, scent);
    }



    private int selectSize(int[] sizes,
                           String[] prices) {

        System.out.println();

        System.out.println("Select your size:");

        String[] sizeOptions = new String[sizes.length];

        for (int sizeIndex = 0;
             sizeIndex < sizes.length;
             sizeIndex++) {

            sizeOptions[sizeIndex] = sizes[sizeIndex] + " mL";
            System.out.println(
                    (sizeIndex + 1) + ") " + sizeOptions[sizeIndex] + " - $" + prices[sizeIndex]);
        }

        int choice = inputHelper.readChoice(sizeOptions);
        return sizes[choice - 1];
    }



    public ScentedCandle selectScentedCandle() {

        System.out.println();

        System.out.println("========== SCENTED CANDLES ==========");

        System.out.println();

        System.out.println("Bring your favorite fragrance into your home.");
        System.out.println("All scented candles are $25.00.");

        String scent = inputHelper.chooseOption("Select a candle scent:", CANDLE_SCENTS);

        return new ScentedCandle(scent);
    }
}
