

public class ConstructorOverloading {
    String name;
    int id; 
    float cgpa;

    ConstructorOverloading(String name, int id)
    {
        this.name = name;
        this.id=id;;
    }
    ConstructorOverloading(String name, int id, float cgpa){
        //should be the first statement in the constructor
        this(name,id); //constructor chaining: Instead of repeating the same assignment lines across multiple constructors, one        constructor calls another constructor in the same class using this(...).
        this.cgpa = cgpa;
    }
    public static void main(String[] args)
    {
        ConstructorOverloading obj1 = new ConstructorOverloading("Aditya",26);
        System.out.println(obj1.name+obj1.id);
        ConstructorOverloading obj2 = new ConstructorOverloading("Aditya",26,9.5f);
        System.out.println(obj2.name+obj2.id+obj2.cgpa); 
    }
}
