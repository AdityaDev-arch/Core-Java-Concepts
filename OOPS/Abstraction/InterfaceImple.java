interface Payment{
    public void pay(); // This is an abstract method, it does not have a body
}

class UPIpayment implements Payment{
    @Override
    public void pay(){
        System.out.println("Payment done using UPI");
    }
}

public class InterfaceImple {
    public static void main(String[] args){
        Payment payment = new UPIpayment();
        payment.pay();
    }
}
