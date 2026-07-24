import java.util.Scanner;
public class Problemthree {
    public static void main(String[] args) {
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a float value:");
            float f = sc.nextFloat();
            System.out.println("Enter a integer value:");
            int i = sc.nextInt();
            float sum = f+i;
            System.out.println("Sum:"+sum);
        }
    }
}
