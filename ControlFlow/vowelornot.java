import java.util.*;
public class vowelornot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);
        
        if(Character.isLetter(ch))
        {
            switch (Character.toLowerCase(ch))
            {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                
                    System.out.println("Vowel");
                    break;
                
                default:
                    System.out.println("Consonant");
            }
       }
        else
        {
            System.out.println("Invalid input. Please enter an alphabetic character.");
        }
        sc.close();
    }
}
