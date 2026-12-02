

public class Smartphone {
    String model;
    int ram;
    int storage;

    Smartphone(String model, int ram, int storage)
    {
        this.model = model;
        this.ram = ram;
        this.storage = storage;
    }

    void printSpecs()
    {
        System.out.println("Model: "+ model+"\nRAM: "+ram+"\nStorage:"+storage);
    }

    public static void main(String[] args) {
        Smartphone GalaxyS24 = new Smartphone("Samsung", 64, 256);
        Smartphone Iphone15 = new Smartphone("Iphone", 64, 1000);

        GalaxyS24.printSpecs();
        Iphone15.printSpecs();
    }
}
