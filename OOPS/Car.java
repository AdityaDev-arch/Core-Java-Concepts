

public class Car {
    String brand;
    int speed;
    
    void showDetails()
    {
        System.out.println("Brand: "+ brand + "\nSpeed: "+speed);
    }
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.brand = "Tesla";
        myCar.speed = 120;

        myCar.showDetails();
    }
}
