import java.util.*;

public class medianofarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 1. Get input for the first array
        System.out.println("Size of array1:");
        int m = sc.nextInt();
        int[] arr1 = new int[m];
        System.out.println("Enter elements of array1:");
        for(int i = 0; i < m; i++) {
            arr1[i] = sc.nextInt();
        }

        // 2. Get input for the second array
        System.out.println("Size of array2:");
        int n = sc.nextInt();
        int[] arr2 = new int[n];        
        System.out.println("Enter elements of array2:");
        for(int i = 0; i < n; i++) {
            arr2[i] = sc.nextInt();
        }

        // 3. Merge both arrays into one
        int[] merged = new int[m + n];
        for(int i = 0; i < m; i++) {
            merged[i] = arr1[i];
        }
        for(int i = 0; i < n; i++) {
            merged[m + i] = arr2[i];
        }

        // 4. Sort the merged array to find the median
        Arrays.sort(merged);

        // 5. Calculate the median 
        double median;
        int total = merged.length;
        if (total % 2 == 1) {
            // Odd length: pick the exact middle
            median = merged[total / 2];
        } else {
            // Even length: average the two middle numbers 
            median = (merged[total / 2 - 1] + merged[total / 2]) / 2.0;
        }

        System.out.println("The median is: " + median);
    }
}