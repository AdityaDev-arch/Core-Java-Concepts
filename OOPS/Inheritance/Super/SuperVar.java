class Vehicle{
    int maxSpeed = 120;
}
class Car extends Vehicle{
    int maxSpeed = 180;
    void display(){
        System.out.println("Vehicle max speed:"+ super.maxSpeed); //super keyword is used to access the variable of parent class. Here we are accessing the maxSpeed variable of Vehicle class. We can also access the maxSpeed variable of Car class by using this.maxSpeed or simply maxSpeed.
        System.out.println("Car max speed:"+maxSpeed);

    }
}

public class SuperVar {
    public static void main(String[] args){
        Car c = new Car();
        c.display();
    }
}
