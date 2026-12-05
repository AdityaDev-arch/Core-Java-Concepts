abstract class Vehicle{
    abstract void start();

    void stop(){
        System.out.println("Vehicle stopped");
    }
}
class Car extends Vehicle{
    void start(){
        System.out.println("Car is a vehicle and it started");
    }
}

public class AbstractClass {
    public static void main(String[] args){
        //Vehicle v = new Vehicle(); // This line will cause a compilation error because we cannot instantiate an abstract class
        Vehicle v = new Car(); 
        v.start();
        v.stop();
    }
}
