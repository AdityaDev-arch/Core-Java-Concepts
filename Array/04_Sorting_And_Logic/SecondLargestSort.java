import java.util.*;
public class SecondLargestSort {
    public static void main(String[] args)
    {
        int[] arr = {12,33,36,67,55};
        Arrays.sort(arr); //to sort array
        System.out.println(Arrays.toString(arr)); //print array without for loop

        int largest = arr[arr.length - 1]; //last element of sorted array is the largest
        int secondLargest = arr[arr.length - 2]; //second last element of sorted array is the second largest

        System.out.println("Largest:" + largest);
        System.out.println("Second largest:" + secondLargest);
    }
}
