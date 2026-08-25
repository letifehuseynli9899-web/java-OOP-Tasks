package OnlineShopping;

public class OrderService {
    //Sonra OrderService class-ı yazın. Bu class
    //konstruktorda PaymentMethod, Notification və Receipt interface-lərini qəbul etsin, yəni
    //konkret class deyil, interface tipində field saxlasın. processOrder(double amount) method-u
    //ardıcıl olaraq ödənişi etsin, müştəriyə bildiriş göndərsin və qəbzi eksport etsin. Main-də bir
    //müştəri kartla ödəyib email alsın və PDF qəbz alsın, başqa müştəri nağd ödəyib SMS alsın və
    //CSV qəbz alsın.
    private PaymentMethod paymentMethod;
    private Notification notification;
    private Receipt receipt;
    public OrderService(PaymentMethod paymentMethod,Notification notification,Receipt receipt){
        this.notification=notification;
        this.paymentMethod=paymentMethod;
        this.receipt=receipt;

    }
    public void processOrder(double amount){
        paymentMethod.pay(amount);
        notification.send("Sifarisiniz qebul olundu");
        receipt.export("Mebleg: "+ amount+"qebul olundu ");
    }
}
