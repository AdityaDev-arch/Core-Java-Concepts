import java.util.*;
public class BuiltInBinarySearch {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[] arr = {12,33,45,67,32,29};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.print("Target:");
        int target = sc.nextInt();
        int result = Arrays.binarySearch(arr, target);
        if(result >= 0)
        {
            System.out.println("Element found at:"+result);
        }
        else{
            System.out.println("Element not found");
        }
    }
}
