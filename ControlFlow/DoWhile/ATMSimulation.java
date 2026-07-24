import java.util.*;

public class ATMSimulation {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int secretPin = 1234;
        int pin;
        do { 
            System.out.println("Enter the pin");
            pin = sc.nextInt();

        } while (pin != secretPin);
        System.out.println("Access granted!");
        sc.close();
    }
}
