class Vehicle{
    void start(){
        System.out.println("Vehicle starts");
    }
}

class FourWheeler extends Vehicle{
    void wheels(){
        System.out.println("Has 4 wheels");
    }
}

class Car extends FourWheeler{
    void drive(){
        System.out.println("Car is driving");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args){
        Vehicle v = new Vehicle();
        v.start(); //parent class can access its own methods
        // v.wheels(); //parent class cannot access methods of child class. It can only access methods of its own class. Hence it cannot access wheels() method of FourWheeler class. It can only access start() method of Vehicle class.

        FourWheeler fw = new FourWheeler();
        fw.start(); //child class can access methods of parent class
        fw.wheels(); //child class can access its own methods
        //fw.drive(); //child class cannot access methods of its child class. It can only access methods of its own class and parent class. Hence it cannot access drive() method of Car class. It can only access start() method of Vehicle class and wheels() method of FourWheeler class.

        Car c = new Car();
        c.start(); //child class can access methods of parent class
        c.wheels(); //child class can access methods of its parent class
        c.drive(); //child class can access its own methods
    }
}
