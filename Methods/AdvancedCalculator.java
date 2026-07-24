import java.util.*;

public class AdvancedCalculator {
    public static double add(double a, double b)
    {
        return a+b;
    }
    public static double subtract(double a, double b)
    {
        return a-b;
    }
    public static double multiply(double a, double b)
    {
        return a*b;
    }
    public static double divide(double a, double b)
    {
        return a/b;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        boolean keepRunning = true;
        while(keepRunning)
        {
            System.out.println("Enter the first number:");
            double a = sc.nextDouble();

            System.out.println("Enter the operator(+ , - , * , / ):");
            char choice = sc.next().charAt(0);

            System.out.println("Enter the second number:");
            double b = sc.nextDouble();

            switch(choice)
            {
                case '+':
                    System.out.println("Result:" + add(a, b));
                    break;
                
                case '-':
                    System.out.println("Result:"+ subtract(a, b));
                    break;
                
                case '*':
                    System.out.println("Result:" + multiply(a, b));
                    break;

                case '/':
                    if(b != 0)
                    {
                        System.out.println("Result:" + divide(a, b));
                    }
                    else{
                        System.err.println("Division by zero not allowed");
                    }
                    break;
                
                default:
                    System.err.println("Invalid Choice");
            }
            System.out.println("Do you want to continue: y/n");
            char response = sc.next().toLowerCase().charAt(0);
            if(response == 'n')
            {
                keepRunning = false;
                System.err.println("Thank you for using calculator!");
            }
        }
    }

}
