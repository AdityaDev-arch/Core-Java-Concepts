public class SimpleMethod {
    void displayMotto()
    {
        System.out.println("Learning Java Step by Step!");
    }
    public static void main(String[] args) {
        SimpleMethod obj = new SimpleMethod();
        obj.displayMotto();
        obj.displayMotto();
        obj.displayMotto();
    }
}
