

public class Problemtwo {
    public static void main(String[] args)
    {
        double priceitem = 29.89;
        double quantity = 45.78;
        double totalcost = priceitem * quantity;
        System.out.println("Total cost in double:"+totalcost);
        int totalcostint = (int)totalcost;
        System.out.println("Total cost in int:"+totalcostint);
    }
}
