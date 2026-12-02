

public class Studentt {
    String name;

    //The constructor initializes the instance variable name with the value passed during object creation. 
    Studentt(String name){
        this.name = name; //The this keyword refers to the current object.
    }
    public static void main(String[] args){
        Studentt s1 = new Studentt("Aditya");
        System.out.println("Name:"+s1.name);
    }
}
