public class SideItem extends MealOrder{

    protected static String sideItem;

    protected static double frenchFriesPrice = 2.5;
    protected static double applePiePrice = 3.5;
    protected static double nuggetsPrice = 4.36;
    protected static double chocolateSundayPrice = 5.99;
    protected static double cheeseSticksPrice = 3.45;

    protected static double totalPrice;

    public SideItem(double price, double totalPrice) {
        super(price, totalPrice);
    }

    public SideItem() {
        super();
    }

    public static String getSideItem(String sideItemType) {
        return switch (sideItemType) {
            case "French Fries" ->  frenchFries();
            case "Chocolate Sunday" -> chocolateSunday();
            case "Apple Pie" -> applePie();
            case "Cheese Sticks" -> cheeseSticks();
            case "Nuggets" -> nuggets();
            default -> invalidValue(); //I need to set an invalid value someway
        };
    }

    public void orderSideItem() {
        System.out.println("""
                -SELECT YOUR SIDE ITEM-
                \u2022 French Fries [$"""  + frenchFriesPrice + "]"+ """

                \u2022 Chocolate Sunday [$"""  + chocolateSundayPrice + "]"+ """

                \u2022 Apple Pie [$"""  + applePiePrice + "]"+ """

                \u2022 Cheese Sticks [$"""  + cheeseSticksPrice + "]"+ """

                \u2022 Nuggets [$"""  + nuggetsPrice + "]");
         sideItem = scanner.nextLine();
        if (sideItem.equalsIgnoreCase("French Fries")) {
            totalPrice += frenchFriesPrice;
        } else if (sideItem.equalsIgnoreCase("Chocolate Sunday")) {
            totalPrice += chocolateSundayPrice;
        } else if (sideItem.equalsIgnoreCase("Apple Pie")) {
            totalPrice += applePiePrice;
        }else if (sideItem.equalsIgnoreCase("Cheese Sticks")) {
            totalPrice += cheeseSticksPrice;
        }else if (sideItem.equalsIgnoreCase("Nuggets")) {
            totalPrice += nuggetsPrice;
        }
    }


    private static String nuggets() {
        return "";
    }

    private static String cheeseSticks() {
        return "";
    }

    private static String applePie() {
        return "";
    }

    private static String chocolateSunday() {
        return "";
    }

    private static String frenchFries() {
        return "";
    }

    private static String invalidValue() {
        System.out.println("Invalid value");
        return null;
    }
}
