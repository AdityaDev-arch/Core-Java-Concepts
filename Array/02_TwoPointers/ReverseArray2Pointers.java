import java.util.Arrays;

public class ReverseArray2Pointers {
    public static void main(String[] args)
    {
        int[] arr= {10,20,30,40,50,60};
        System.out.println("Original array:"+Arrays.toString(arr));
        
        int left = 0;
        int right = arr.length-1;
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
        System.out.println("Reversed array:"+Arrays.toString(arr));
    }
}