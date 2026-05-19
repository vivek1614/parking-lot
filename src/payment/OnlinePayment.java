package payment;

public class OnlinePayment implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Online Payment");
    }
}
