package While;
import java.util.Scanner;

public class CalculatorMenu {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        boolean keepRunning = true;
        while(keepRunning)
        {
            System.out.println("Enter first number:");
            double num1 = sc.nextDouble();

            System.out.println("Enter operator: (+ , - , * , / , % )");
            char choice = sc.next().charAt(0);

            System.out.println("Enter second number: ");
            double num2 = sc.nextDouble();

            switch (choice) {
                case '+':
                    System.out.println("Addition: "+(num1+num2));
                    break;
                case '-':
                    System.out.println("Substraction:"+(num1-num2));
                    break;
                case '*':
                    System.out.println("Multiplication: "+(num1*num2));
                    break;
                case '/':
                    if(num2 != 0)
                    {
                        System.out.println("Division: "+(num1/num2));
                    }
                    else{
                        System.out.println("Error: Division by zero is not allowed.");
                    }
                    break;
                case '%':
                    System.out.println("Modulus: "+(num1%num2));
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to perform another operation? (y/n)");
            char response = sc.next().toLowerCase().charAt(0);
            if(response == 'n')
            {
                keepRunning = false;
                System.out.println("Thank you for using the calculator!");
            }
        }
    }
}