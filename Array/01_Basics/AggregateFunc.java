

public class AggregateFunc {
    public static void main(String[] args) {
        int[] arr = {45,7,18,17,21};
        int sum = 0;
        for(int i=0; i<arr.length; i++)
        {
            sum += arr[i];
        }
        System.out.println("Sum of elements:"+ sum);
        System.out.println("Average of elements:"+ (double) sum/arr.length);
    }
}
