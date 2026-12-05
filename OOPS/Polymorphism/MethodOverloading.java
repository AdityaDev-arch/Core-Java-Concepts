class Helper{
    public int area(int l){
        return l*l;
    }

    public int area(int l, int b){
        return l*b;
    }
}

public class MethodOverloading {
    public static void main(String[] args){
        Helper h = new Helper();
        System.out.println("Area of square: "+h.area(5));
        System.out.println("Area of rectangle: "+h.area(5,10));
    }
}
