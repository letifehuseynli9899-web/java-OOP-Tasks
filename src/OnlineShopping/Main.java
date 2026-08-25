package OnlineShopping;

public class Main {
    //Main-də bir müştəri kartla ödəyib email alsın və PDF qəbz alsın, başqa müştəri nağd ödəyib SMS alsın və
    //CSV qəbz alsın.
    public static void main(String[] args) {
        OrderService n1= new OrderService(new CardPayment(),new EmailNotification(),new PdfReceipt());
        n1.processOrder(130);
        System.out.println();
        OrderService n2= new OrderService(new CashPayment(),new SmsNotification(),new CsvReceipt());
        n2.processOrder(50);
        System.out.println();
    }
}
