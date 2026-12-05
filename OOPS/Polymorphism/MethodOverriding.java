class Parent{
    void show(){
        System.out.println("I am a parent class");
    }
}
class Child1 extends Parent{
    @Override
    void show(){
        System.out.println("I am child 1");
    }
}
class Child2 extends Parent{
    @Override
    void show(){
        System.out.println("I am child2");
    }
}
public class MethodOverriding{
    public static void main(String[] args){
        Parent p;

        p = new Parent();
        p.show();

        Parent p2 = new Child1();
        p2.show();

        Parent p3 =  new Child2();
        p3.show();
    }

}