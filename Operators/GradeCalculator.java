import java.util.Scanner;
public class GradeCalculator{
    public static void main(String[] args)
    {  
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your score: ");
        int score = sc.nextInt();

        if(90 <= score && score <= 100)
        {
            System.out.println("You're a Grade A student");
        }
        else if(80 <= score && score < 90)
        {
            System.out.println("You're a Grade B student");
        }
        else{
            System.out.println("You're a Grade C student");
        }

        String result = (score >= 80 && score <= 100)?"Passed":"Failed";
        System.out.println(result);
    }
}