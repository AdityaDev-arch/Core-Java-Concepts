public class BubbleSort {

    public static void main(String[] args)
    {
        int [] arr = {1,4,2,6,8,9,3,5,7};
        bubbleSort(arr);
        for(int i : arr) //in for each loop, we can iterate through the array and print the elements of the array. Here i is a variable that takes the value of each element in the array arr one by one.
        {
            System.out.print(i+" ");
        }
    }
    public static void bubbleSort(int arr[])
    {
        for (int i = 0; i < arr.length - 1; i++){ //runs from the first element to the last element.
            for(int j = 0; j < arr.length - i - 1; j++) //arr.length-i-1 means the furthest element to check in the current pass, not the last sorted index, the last index of unsorted portion. In the first pass we check all elements, in the second pass we check all elements except the last one, in the third pass we check all elements except the last two and so on.
            {
                //swapping logic
                if(arr[j]<arr[j+1]) //if the current element is greater than the next element, then we swap them. This is because we want to sort the array in ascending order. If we want to sort in descending order, we can change the condition to arr[j]<arr[j+1].
                {
                    int temp = arr[j]; 
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        } 
    }
}