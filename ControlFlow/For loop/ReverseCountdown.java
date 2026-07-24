
import java.util.*;
public class ReverseCountdown {
    public static void main(String[] args) {
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number to start countdown:");
            int num = sc.nextInt();
            for (int i = num; i>= 1; i--)
            {
                System.out.println(i);
            }
            System.out.println("Blast off!");
            sc.close();
        }
    }
}
