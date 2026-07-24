public class Eligibility {
void checkVoting(int age)
{
    if(age >= 18)
    {
        System.out.println("You are eligible to vote");
    }
    else{
        System.out.println("Wait for "+(18-age)+" years");
    }
}public static void main(String[] args) {
    Eligibility obj = new Eligibility();
    obj.checkVoting(20);
    obj.checkVoting(15);
}
}
