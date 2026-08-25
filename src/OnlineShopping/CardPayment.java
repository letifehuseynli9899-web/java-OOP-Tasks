package OnlineShopping;

public class CardPayment implements PaymentMethod {
    //Odenis, bildiriş və qəbz capini bir yere yığın. Əvvəlcə PaymentMethod interface-i yaradın,
    //içində pay(double amount) olsun, CardPayment, CashPayment və MobilePayment class-larını
    //implement edin. Sonra Notification interface-i yaradın, send(String message) method-u ilə,
    //və EmailNotification, SmsNotification class-larını yazın. Üçüncü olaraq Receipt interface-i
    //yaradın, export(String data) method-u olsun, PdfReceipt və CsvReceipt class-larını
    //implement edin, plus interface-ə default printHeader() method-u əlavə edin ki, hər qəbzin
    //başlığı hazır gəlsin.
    //Sonra OrderService class-ı yazın. Bu class
    //konstruktorda PaymentMethod, Notification və Receipt interface-lərini qəbul etsin, yəni
    //konkret class deyil, interface tipində field saxlasın. processOrder(double amount) method-u
    //ardıcıl olaraq ödənişi etsin, müştəriyə bildiriş göndərsin və qəbzi eksport etsin. Main-də bir
    //müştəri kartla ödəyib email alsın və PDF qəbz alsın, başqa müştəri nağd ödəyib SMS alsın və
    //CSV qəbz alsın.
    @Override
    public void pay(double amount){
        System.out.println("Kartla odenis edildi");
    }
}
