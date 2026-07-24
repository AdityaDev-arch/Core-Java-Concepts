import java.util.*;

public class ArraySearch {
    public static void main(String[] args) {
        {
            int arr[] = {45,7,18,17,21};
            boolean found = false;
            int foundIndex = -1;

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number to search for:");
            int searchElem = sc.nextInt();

            for(int i=0; i<arr.length;i++)
            {
                if(arr[i] == searchElem)
                {
                    found = true;
                    foundIndex = i;
                    break;
                }
            }
            if(found)
            {
                System.out.println("Found it at:" + foundIndex);
            }
            else{
                System.err.println("Not in the list");
            }
        }
    }
}
