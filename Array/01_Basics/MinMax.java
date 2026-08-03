public class MinMax {
    public static void main(String[] args)
    {
        int arr[] = {45,7,18,17,21};
        int min = arr[0];
        int max = arr[0];

        for(int i=0; i<arr.length; i++)
        {
            //to find maximum element
            if(arr[i] > max)
            {
                max = arr[i];
            }

            //to find minimum element
            if(arr[i] < min)
            {
                min = arr[i];
            }

        }
            System.out.println("Maximum:"+max);
            System.out.println("Minimum:"+min);
    }
}
