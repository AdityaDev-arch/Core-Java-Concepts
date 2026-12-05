class Person{
    void display(){
        System.out.println("This is a person");
    }
}

class Student extends Person{
    void display(){
        System.out.println("This is a student");
    }
    void show(){
        display(); //this will call the display() method of Student class. If we want to call the display() method of Person class, we can use super keyword. super.display();
        super.display();
    }
}

public class SuperMethod {
    public static void main(String[] args){
        Student s = new Student();
        s.show();
    }
}
