public class SecondLargestWithoutSort {
    public static void main(String[] args)
    {
        int arr[] = {23,41,78,94,66};
        int largest = arr[0];
        int secondLargest = arr[0];
        // i = 1 because index 0 is already being used and we would compare the first element with itself which is unnecessary
        for(int i = 1; i < arr.length; i++)
        {
            // if element is larger than largest than it becomes new largest and the old largest becomes the new second largest
            // so this if is basically is to find new largest element and also new secondLargest 
            if(arr[i] > largest)
            {
                secondLargest = largest;
                largest = arr[i];
            }

            // what if the element is less than largest but more than secondLargest, so it becomes the new secondLargest
            // so this else if is necessary to find the new secondLargest only
            else if(arr[i] > secondLargest && arr[i] != largest)
            {
                secondLargest = arr[i];
            }
        }
        System.out.println("Largest:"+largest);
        System.out.println("Second Largest:"+secondLargest);

    }
}
