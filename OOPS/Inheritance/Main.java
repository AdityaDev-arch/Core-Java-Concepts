class Animal{
    void information(){
        System.out.println("Animal is a living being");
    }
    void sound(){
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal{
    
    void info(){
        System.out.println("Dog is human's best friend");
    }
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}

class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}

public class Main {
    public static void main(String[] args){
        Animal a = new Animal();
        a.sound();
        // a.info(); //parent class cannot access methods of child class. It can only access methods of its own class. Hence it cannot access info() method of Dog class. It can only access info() method of Animal class.
        a.information();

        Dog d = new Dog();
        d.info();
        d.sound();
        d.information();

        Animal d2 = new Dog(); //we can create object of child class and assign it to parent class reference variable. This is called upcasting. We can only access methods of parent class using parent class reference variable. We cannot access methods of child class using parent class reference variable.
        d2.sound();
        d2.information();   

        Cat c = new Cat();
        c.sound();
        // c.info(); //child class cannot access methods of other child class or parent class. It can only access methods of its own class and parent class. Hence it cannot access info() method of Dog class. It can only access info() method of Animal class.
        c.information();


        //we can create object of child class and access methods of parent class and the child class itself. 
    }
    
}
