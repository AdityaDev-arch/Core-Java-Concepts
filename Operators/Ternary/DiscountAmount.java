
import java.util.*;

public class DiscountAmount {
    public static void main(String[] args) {
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the bill amount:");
            int billAmount = sc.nextInt();
            double discount = billAmount > 100 ? billAmount * 0.10 : 0;
            System.out.println("Discount Amount: "+discount);
        }
    }
}
