class Vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
}
class Car extends Vehicle{

    void start(){
        System.out.println("Car is starting");
    }
    void drive(){
        System.out.println("Car is driving");
    }
}
public class SingleInheritance{
    public static void main(String[] args){
        Car c = new Car();
        c.start(); //child class can access methods of parent class
        c.drive(); //child class can access its own methods

        Vehicle v = new Vehicle();
        v.start(); //parent class can access its own methods
        // v.drive(); //parent class cannot access methods of child class. It can only access
        // methods of its own class. Hence it cannot access drive() method of Car class. It can only access start() method of Vehicle class.
}
}