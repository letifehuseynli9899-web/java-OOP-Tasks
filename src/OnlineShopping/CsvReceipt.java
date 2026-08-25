package OnlineShopping;

public class CsvReceipt implements Receipt{
    @Override
    public void export(String data) {
        printHeader();
        System.out.println("CSV qebz yaradildi");
    }
}
