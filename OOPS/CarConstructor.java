

public class CarConstructor {
    String brand;
    int speed;

    CarConstructor(String b, int s)
    {
        brand = b;
        speed = s;
    }

    void showDetails()
    {
        System.err.println("Brand: "+brand+"\nSpeed: "+speed);
    }

    public static void main(String[] args) {
        {
            CarConstructor car1 = new CarConstructor("BMW", 150);
            CarConstructor car2 = new CarConstructor("Audi", 140);

            car1.showDetails();
            car2.showDetails();
        }
    }
}
