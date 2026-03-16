public class Hamburger extends MealOrder {

    private   double baconBurgerPrice = 12.59;
    private   double eggBurgerPrice = 10.99;
    private   double cheeseBurgerPrice = 13.99;

    protected static String firstTopping;
    protected static String secondTopping;
    protected static String thirdTopping;
    protected static String hamburger;

    private   double extraCheesePrice = 0.66;
    private   double pepperPrice = 0.30;
    private   double extraOnionPrice = 0.45;
    private   double bqqSaucePrice = 0.12;

    protected static double totalPrice;


    public Hamburger(double price, double totalPrice) {
        super(price, totalPrice);
        totalPrice();
    }

    public Hamburger() {
        super();
    }


    //BURGER TYPES
    public static String getBurger(String burgerType) {
        return switch (burgerType) {
            case "Bacon Burger" -> baconTypeBurger();
            case "Egg Burger" -> eggTypeBurger();
            case "Cheese Burger" -> cheeseTypeBurger();
            default -> invalidValue(); //I need to set an invalid value someway
        };
    }

    public double burgerOrder() {
        System.out.println("""
                -SELECT YOUR BURGER-
                \u2022 Bacon Burger [$"""  + baconBurgerPrice + "]"+ """

                \u2022 Egg Burger [$"""  + eggBurgerPrice + "]" + """

                \u2022 Cheese Burger [$"""  + cheeseBurgerPrice + "]");

        hamburger = scanner.nextLine();
        if (hamburger.equalsIgnoreCase("Bacon Burger")) {
           totalPrice += baconBurgerPrice;

        } else if (hamburger.equalsIgnoreCase("Egg Burger")) {
            totalPrice += eggBurgerPrice;
        } else if (hamburger.equalsIgnoreCase("Cheese Burger")) {
            totalPrice += cheeseBurgerPrice;
        }

        return totalPrice;
    }


    public void toppingOrder() {
        System.out.println("Would you like to add some toppings? " +
                "Type 'YES' if you do!... or 'NO' if you don't");
        String yesOrNo = scanner.nextLine();
        if ("Yes".equalsIgnoreCase(yesOrNo)) {
            System.out.println("You can select up to three(3) toppings maximum");

            System.out.println("""
                            -SELECT YOUR TOPPING-
                            \u2022 Extra Cheese [$"""  + extraCheesePrice + "]"+ """

                            \u2022 Pepper [$"""  + pepperPrice + "]"+ """

                            \u2022 Extra Onion [$"""  + extraOnionPrice + "]"+ """

                            \u2022 BBQ Sauce [$"""  + bqqSaucePrice+ "]");
            firstTopping = scanner.nextLine();
            if (firstTopping.equalsIgnoreCase("Extra Cheese")) {
                totalPrice += extraCheesePrice;
            } else if (firstTopping.equalsIgnoreCase("Pepper")) {
                totalPrice += pepperPrice;
            } else if (firstTopping.equalsIgnoreCase("Extra Onion")) {
                totalPrice += extraOnionPrice;
            }else if (firstTopping.equalsIgnoreCase("BBQ Sauce")) {
                totalPrice += bqqSaucePrice;
            }

            System.out.println("----------------------------------------");

            //SECOND TOPPING
            System.out.println("Type 'YES' if you want add a SECOND topping or 'NO' if you don't");
            yesOrNo = scanner.nextLine();

            if ("Yes".equalsIgnoreCase(yesOrNo)) {

                System.out.println("""
                            -SELECT YOUR TOPPING-
                            \u2022 Extra Cheese [$"""  + extraCheesePrice + "]"+ """

                            \u2022 Pepper [$"""  + pepperPrice + "]"+ """

                            \u2022 Extra Onion [$"""  + extraOnionPrice + "]"+ """

                            \u2022 BBQ Sauce [$"""  + bqqSaucePrice + "]");
                secondTopping = scanner.nextLine();
                if (firstTopping.equalsIgnoreCase("Extra Cheese")) {
                    totalPrice += extraCheesePrice;
                } else if (firstTopping.equalsIgnoreCase("Pepper")) {
                    totalPrice += pepperPrice;
                } else if (firstTopping.equalsIgnoreCase("Extra Onion")) {
                    totalPrice += extraOnionPrice;
                }else if (firstTopping.equalsIgnoreCase("BBQ Sauce")) {
                    totalPrice += bqqSaucePrice;
                }

                System.out.println("----------------------------------------");

                //THIRD TOPPING
                System.out.println("Type 'YES' if you want add a THIRD topping or 'NO' if you don't");
                yesOrNo = scanner.nextLine();

                if ("Yes".equalsIgnoreCase(yesOrNo)) {
                    System.out.println("""
                                -SELECT YOUR TOPPING-
                                \u2022 Extra Cheese [$"""  + extraCheesePrice + "]"+ """

                                \u2022 Pepper [$"""  + pepperPrice + "]"+ """

                                \u2022 Extra Onion [$"""  + extraOnionPrice + "]"+ """

                                \u2022 BBQ Sauce [$"""  + bqqSaucePrice + "]");
                    thirdTopping = scanner.nextLine();
                    if (firstTopping.equalsIgnoreCase("Extra Cheese")) {
                        totalPrice += extraCheesePrice;
                    } else if (firstTopping.equalsIgnoreCase("Pepper")) {
                        totalPrice += pepperPrice;
                    } else if (firstTopping.equalsIgnoreCase("Extra Onion")) {
                        totalPrice += extraOnionPrice;
                    }else if (firstTopping.equalsIgnoreCase("BBQ Sauce")) {
                        totalPrice += bqqSaucePrice;
                    }
                }
            }
        }
    }



    static String invalidValue() {
        System.out.println("Invalid value");
        return null;
    }

    private static String cheeseTypeBurger() {
        return null;
    }

    private static String eggTypeBurger() {
        return null;
    }

    private static String baconTypeBurger() {
        return null;
    }


    //TOPPINGS
    public static String toppingOrder(String topping) {
        return switch (topping) {
            case "Extra Cheese" -> extraCheeseTopping();
            case "Pepper" -> pepperTopping();
            case "Extra Onion" -> extraOnionTopping();
            case "BBQ Sauce" -> bbqSauceTopping();
            default -> invalidValue(); //I need to set an invalid value someway later
        };
    }



    private static String bbqSauceTopping() {
        return "";
    }

    private static String extraOnionTopping() {
        return "";
    }

    private static String pepperTopping() {
        return "";
    }

    private static String extraCheeseTopping() {
        return "";
    }



}
