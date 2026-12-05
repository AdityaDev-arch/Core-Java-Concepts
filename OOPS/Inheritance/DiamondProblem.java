interface A{
    default void show(){
        System.out.println("A's show");
    }
}
interface B extends A{
    default void show(){
        System.out.println("B's show");
    }
}
interface C extends A{
    default void show(){
        System.out.println("C's show");
    }
}
class D implements B,C{
    @Override
    public void show(){
        B.super.show(); //we can use super keyword to call the method of the interface which is being implemented by the class. Here we are calling the show() method of interface B. We can also call the show() method of interface C by using C.super.show();
        C.super.show(); //we can use super keyword to call the method of the interface which is being implemented by the class. Here we are calling the show() method of interface C. We can also call the show() method of interface B by using B.super.show();
    }
}
public class DiamondProblem {
    public static void main(String[] args){
        D d = new D();
        d.show();
    }
}
