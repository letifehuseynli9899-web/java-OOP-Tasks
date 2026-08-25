package OnlineShopping;

public class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount){
        System.out.println("Nagd odenis edildi");
    }
}
