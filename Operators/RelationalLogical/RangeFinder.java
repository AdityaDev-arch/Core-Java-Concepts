package Operators.RelationalLogical;
import java.util.*;

public class RangeFinder {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        if(!(num >= 1 &&  num <= 100))
        {
            System.out.println("True");
        }
        else
        {
            System.out.println("False");
        }
    }
}
