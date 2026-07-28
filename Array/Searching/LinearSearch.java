
import java.util.*;

public class LinearSearch {
    public static void main(String[] args)
    {
        boolean found = false;
        int[] numbers = {22,34,56,78,12};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter element to be searched:");
        int target = sc.nextInt();

        for(int i=0; i<numbers.length;i++)
        {
            if(numbers[i]==target)
            {
                System.out.println("Element found at index:"+ i);
                found = true;
                break;
            }
        }
        if(!found)
        {
            System.out.println("Element not found");
        }
    }
}
