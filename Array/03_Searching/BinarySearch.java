import java.util.*;
public class BinarySearch {
    public static void main(String[] args)
    {
        int arr[] = {12,34,56,74,33,90};
        Arrays.sort(arr); //binary search works only on sorted array
        System.out.println(Arrays.toString(arr));
        int low = 0; //first index of array
        int high = arr.length-1; //last index of array
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        boolean isFound = false; //to check if element is found or not
        while(low <= high) //
        {
            //to avoid integer overflow, we can use this formula instead of (low+high)/2
            //it gives exact same result as low = 0 and high in this case is 5, s0 0+(5-0)/2 = 2, which is same as (0+5)/2 = 2
            int mid = low + (high-low)/2; 
            if(arr[mid] == target) //to check if the mid element is equal to target, if yes then we have found the element
            {
                System.out.println("Element found at:"+mid);
                isFound = true; //element found so we set isFound to true
                break; //we found the element, so we can break the looop, no need to check further
            }
            else if(arr[mid] < target) //if the target element is greater than mid, then element is in the right half
            {
                low = mid+1; //it moves to the right subarray
            }
            else //if target is less than mid, then element is in the left half
            {
                high = mid-1; //it moves to the left subarray
            }
        }
        if(!isFound){
            System.out.println("Element not found"); //if element is not there in array, the isFound remains false. so we print element not found 
        }
    }
}
