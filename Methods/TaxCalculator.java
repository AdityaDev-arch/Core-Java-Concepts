public class TaxCalculator {

    private static double amount;
    double calculateTax(double amount)
    {
        return amount * 0.18;
    }
    public static void main(String[] args) {
        TaxCalculator tc = new TaxCalculator();
        double bill = 5000.00;
        double myTax = tc.calculateTax(bill);
        System.out.println("Tax applied: "+myTax);
        System.out.println("Total amount:"+(bill+myTax));
    }
}