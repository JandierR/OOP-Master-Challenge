public class Drink extends MealOrder {

    protected static double small = 1.55;
    protected static double medium = 2.55;
    protected static double large = 3.99;

    protected static String drinkSize;
    protected static String drink;

    protected static double totalPrice;

    public Drink(double price, double totalPrice) {
        super(price, totalPrice);
    }

    public Drink() {
        super();
    }

    public static String getDrink(String drinkType) {
        return switch (drinkType) {
            case "Coca Cola" ->  cocaCola();
            case "Pepsi" -> pepsi();
            case "Seven Up" -> sevenUp();
            case "Root Beer" -> rootBeer();
            default -> invalidValue(); //I need to set an invalid value someway
        };
    }


    public void drinkOrder() {
        System.out.println("""
                        *Select your drink size*
                        Small [$"""  + small + "]" + """

                        Medium [$"""  + medium + "]" + """

                        Large [$"""  + large + "]");
        drinkSize = scanner.nextLine();

        if (drinkSize.equalsIgnoreCase("Small")) {
            totalPrice += small;
        } else if (drinkSize.equalsIgnoreCase("Medium")) {
            totalPrice += medium;
        } else if (drinkSize.equalsIgnoreCase("Large")) {
            totalPrice += large;
        }

        System.out.println("----------------------------------------");

        System.out.println("""
                -SELECT YOUR DRINK-
                \u2022 Coca Cola
                \u2022 Pepsi
                \u2022 Seven Up
                \u2022 Root Beer""");
         drink = scanner.nextLine();
    }

    private static String rootBeer() {
        return "";
    }

    private static String sevenUp() {
        return "";
    }

    private static String pepsi() {
        return "";
    }

    private static String cocaCola() {
        return "";
    }

    private static String invalidValue() {
        System.out.println("Invalid value");
        return null;
    }



}
