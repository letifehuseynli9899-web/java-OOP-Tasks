package OnlineShopping;

public class MobilePayment implements PaymentMethod {
    @Override
    public void pay(double amount){
        System.out.println("Mobille odenis edildi");
    }

}
