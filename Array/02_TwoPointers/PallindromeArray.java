public class PallindromeArray {
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,2,1};
        int left = 0; //first element
        int right = arr.length-1; //last element
        boolean isPallindrome = true; 
        while(left < right) //it runs until there are no pairs to compare. if it is true, then there are still pairs to compare
        {
            if(arr[left] != arr[right]){
                isPallindrome = false;
                break;
            }
            //to check for the next pair
            left++; //increment left pointer to move to next element
            right--; //decrement right pointer to move to previous element
        }
        if(isPallindrome){
            System.out.println("Array is Pallindrome");
        }
        else{
            System.out.println("Array is not a Pallindrome");
        }
    }
}