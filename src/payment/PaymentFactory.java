package payment;

public class PaymentFactory {
    public static PaymentMethod getPaymentMethod(String paymentMethod) {
        if(paymentMethod.equalsIgnoreCase("cash")){
            return new CashPayment();
        } else if(paymentMethod.equalsIgnoreCase("online")){
            return new OnlinePayment();
        }
        return null;
    }
}
