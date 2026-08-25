package OnlineShopping;

public class PdfReceipt implements Receipt{
    @Override
    public void export(String data) {
        printHeader();
        System.out.println("PDF qebz yaradildi");
    }
}
