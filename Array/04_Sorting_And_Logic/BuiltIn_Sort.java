import java.util.*;
public class BuiltIn_Sort{
    public static void main(String[] args)
    {
        int[] numbers = {23,45,12,77,67};
        System.out.println(Arrays.toString(numbers));
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));

        String[] names = {"Aditya", "Piyush", "Nihar", "Pournima", "Sumit"};
        System.out.println(Arrays.toString(names));
        Arrays.sort(names);
        System.out.println(Arrays.toString(names));

        for(int i=numbers.length-1;i>=0;i--)
        {
            System.out.print(numbers[i]+" ");
        }

        for(int i=names.length-1; i>=0 ;i--)
        {
            System.out.print(names[i]+" ");
        }
    }
}