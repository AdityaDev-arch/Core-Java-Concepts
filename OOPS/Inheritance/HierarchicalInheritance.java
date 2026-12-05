class Vehicle{
    void start(){
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle{
    void drive(){
        System.out.println("Car is driving");
    }
}

class Bus extends Vehicle{
    void transport(){
        System.out.println("Bus transports people");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args){
        Vehicle v = new Vehicle();
        v.start(); //parent class can access its own methods
        // v.drive(); //parent class cannot access methods of child class. It can only access methods of its own class. Hence it cannot access drive() method of Car class. It can only access start() method of Vehicle class.
        // v.transport(); //parent class cannot access methods of child class. It can only access methods of its own class. Hence it cannot access transport() method of Bus class. It can only access start() method of Vehicle class.

        Car c = new Car();
        c.start(); //child class can access methods of parent class
        c.drive(); //child class can access its own methods
        //c.transport(); //child class cannot access methods of other child class. It can only access methods of its own class and parent class. Hence it cannot access transport() method of Bus class. It can only access start() method of Vehicle class and drive() method of Car class.

        Bus b = new Bus();
        b.start(); //child class can access methods of parent class
        b.transport(); //child class can access its own methods
        //b.drive(); //child class cannot access methods of other child class. It can only access methods of its own class and parent class. Hence it cannot access drive() method of Car class. It can only access start() method of Vehicle class and transport() method of Bus class.
    }
}
