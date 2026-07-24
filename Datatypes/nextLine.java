
import java.util.Scanner;
//nextLine() reads everything, including spaces, until it reaches the end of the line (which happens when you press "Enter")
public class nextLine {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("This is my name:"+name);
    }
}
