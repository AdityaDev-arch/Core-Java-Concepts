

class encap{
    private int age; //private variable age, can only be accessed within the class encap

    //public getter method to access the private variable age
    public int getAge()
    {
        return age;
    }
     //public setter method to set the value with validation
     public void setAge(int age){
        if(age>0 && age<120)
        {
            this.age = age;
        }
        else{
            System.out.println("Invalid age");
        }
     }
}
public class ExampleOne {
    public static void main(String[] args)
    {
        encap obj = new encap();
        obj.setAge(20);
        int age1 = obj.getAge();
        System.out.println("Age is: "+age1);
        obj.setAge(-20);  //it fails to set the age because of validation in setter method
        int age2 = obj.getAge(); //it returns the previous value of age because the setter method failed to set the new value due to validation
        System.out.println("Age is: "+age2); //hence it prints the previous value of age which is 20 again after invalid age is set. It does not print -20 because the setter method failed to set the new value due to validation.
    }
}
