import java.util.*;
public class FastFoodOrderingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Welcome! Choose an item:\\n1. Pizza\\n2. Burger");
        int item = sc.nextInt();

        switch (item)
        {
            case 1:
                System.out.println("You chose Pizza! Choose toppings:C for Cheese P for Pepperoni");
                char pizzaType = sc.next().toUpperCase().charAt(0);
                switch (pizzaType)
                {
                    case 'C':
                        System.out.println("Order: Cheese Pizza");
                        break;
                    case 'P':
                        System.out.println("Order: Pepperoni Pizza");
                        break;
                    default:
                        System.out.println("Invalid toppings");
                }
                break;
            case 2:
                System.out.println("You chose Burger! Choose a variant: V for Veggie N for Non-Veggie");
                char burgerType = sc.next().toUpperCase().charAt(0);
                switch (burgerType)
                {
                    case 'V':
                        System.out.println("Order: Veggie Burger");
                        break;
                    case 'N':
                        System.out.println("Order: Non-Veggie Burger");
                        break;
                    default:
                        System.out.println("Invalid variant");
                }
                break;
            default:
                System.out.println("Invalid item");
        }
        sc.close();
    }
}
