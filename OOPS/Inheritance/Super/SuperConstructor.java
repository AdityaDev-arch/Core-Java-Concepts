class Person{
    Person(String name){
        System.out.println("Person name:"+name);
    }
}

class Student extends Person{
    Student(){
        super("Aditya"); //super keyword is used to call the constructor of parent class. Here we are calling the constructor of Person class and passing the name "Aditya" as an argument. We can also call the constructor of Person class without passing any argument by using super();. But in that case, we need to have a default constructor in Person class.
        System.out.println("Student is a person");
    }
}

public class SuperConstructor {
    public static void main(String[] args){
        Student s = new Student();
    }
}
