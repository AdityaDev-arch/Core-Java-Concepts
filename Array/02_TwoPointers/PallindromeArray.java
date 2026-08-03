public class PallindromeArray {
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,2,1};
        int left = 0;
        int right = arr.length-1;
        boolean isPallindrome = true;
        while(left < right)
        {
            if(arr[left] != arr[right]){
                isPallindrome = false;
                break;
            }
            left++;
            right--;
        }
        if(isPallindrome){
            System.out.println("Array is Pallindrome");
        }
        else{
            System.out.println("Array is not a Pallindrome");
        }
    }
}