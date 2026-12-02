

public class Parameterized {
    String name;
    int id;

    Parameterized(String name, int id)
    {
        this.name = name;
        this.id = id;
    }
    public static void main(String[] args)
    {
        Parameterized obj = new Parameterized("Pournima",11);
        System.out.println(obj.name+obj.id);
    }
}
