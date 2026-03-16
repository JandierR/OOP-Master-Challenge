import java.util.Scanner;

public class MealOrder{
    protected double price;

    private static double totalPrice;


    protected static Scanner scanner = new Scanner(System.in);


    public MealOrder(double totalPrice, double price) {
        this.totalPrice = totalPrice;
        this.price = price;
    }

    public MealOrder() {
        super();
    }

    public void addTotal(double price) {
        this.totalPrice += price;
    }


    public static String orderType(String orderSelection) {
        return switch (orderSelection) {
            case "1" -> personalizedOrder();
            case "2" -> deluxeOrder();
            default -> invalidValueOrderType(); //I need to set an invalid value someway
        };
    }


    public static void order() {
        System.out.println("""
                    |------------------------------------------------|
                    |       What type of order would you like?       |
                    |------------------------------------------------|

                    -----> Personalize meal order (Type '1')

                    or

                    -----> Deluxe meal (Type '2')
                    """);
    }

    public static void totalPrice() {


        System.out.println("Your meal order list is:");
        System.out.println("-"+Hamburger.hamburger);
        if (Hamburger.firstTopping != null) {
            System.out.println("-"+Hamburger.firstTopping);
//            Hamburger.firstTopping.
        }if (Hamburger.secondTopping != null) {
            System.out.println("-"+Hamburger.secondTopping);
        }if (Hamburger.thirdTopping != null) {
            System.out.println("-"+ Hamburger.thirdTopping);
        }

        totalPrice = Drink.totalPrice + SideItem.totalPrice + Hamburger.totalPrice;
        System.out.println("-" + Drink.drinkSize + " " + Drink.drink);
        System.out.println("-"+SideItem.sideItem);
        System.out.println("The total is $" + totalPrice);
    }




    private static String invalidValueOrderType() {
        System.out.println("Invalid value. Try again");
        return "";
    }

    private static String deluxeOrder() {
        return "";
    }

    private static String personalizedOrder() {
        return "";
    }


}


