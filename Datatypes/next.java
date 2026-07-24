import java.util.Scanner;
//the next() method stops reading as soon as it encounters a space
public class next{
    public static void main(String[] args) {
        System.out.println("Enter your name:");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.next();
        System.out.println("This is my name:"+name);
    }
}