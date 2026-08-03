import java.util.*;

public class LinearSearch {
    public static void main(String[] args)
    {
        boolean found = false; //to check if element is found or not
        int[] numbers = {22,34,56,78,12};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter element to be searched:");
        int target = sc.nextInt();

        for(int i=0; i<numbers.length;i++)
        {
            if(numbers[i]==target)
            {
                System.out.println("Element found at index:"+ i);
                found = true; //element is there in the array, so we set found to true
                break; //we can break the loop as we have found the element, no need to check further
            }
        }
        if(!found)
        {
            System.out.println("Element not found"); //if found is false, then element is not there in the array
        }
    }
}
