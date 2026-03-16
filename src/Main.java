import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hamburger myBurger = new Hamburger();
        Drink myDrink = new Drink();
        SideItem mySideItem = new SideItem();

        MealOrder myTotalPrice = new MealOrder();

        while (true) {
            MealOrder.order();
            String orderType = scanner.nextLine();
            if ("1".equalsIgnoreCase(orderType)) {

                myBurger.burgerOrder();
                System.out.println("----------------------------------------");
                myBurger.toppingOrder();
                System.out.println("----------------------------------------");
                myDrink.drinkOrder();
                System.out.println("----------------------------------------");
                mySideItem.orderSideItem();
                System.out.println("----------------------------------------");
                myTotalPrice.totalPrice();
                break;
            } else if ("2".equalsIgnoreCase(orderType)) {
                System.out.println("""
                        --------------------------------
                            *You selected DELUXE meal*
                        --------------------------------
                        It includes:
                        
                        -Triple meat and bacon burger
                        -One large drink
                        -Large French Fries
                        
                        --------------------------------
                        [The total would be $15.99]
                        --------------------------------
                        """);
                break;
            }
        }
    }
}















