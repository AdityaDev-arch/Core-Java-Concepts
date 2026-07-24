import java.util.*;

public class BmiCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter weight in kilograms:");
        double weight = sc.nextDouble();
        System.out.println("Enter height in meters:");
        double height = sc.nextDouble();

        double bmi = weight / Math.pow(height,2);
        System.out.printf("Your BMI is: %.2f",bmi);
    }
}
