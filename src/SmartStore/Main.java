package SmartStore;

public class Main {
    public static void main(String[] args) {
        Telefon telefon=new Telefon("iphone 15 ",2000,5000);
        Noutbook noutbook=new Noutbook("Lenovo ",3200,16);
        Kassa kassa=new Kassa();

        kassa.odenisHesabla(telefon.qiymet);
        kassa.odenisHesabla(telefon.qiymet,8);

        Sifaris s1=new Sifaris();
        Sifaris s2=new Sifaris();

        Qebzgenaratoru qebz=new Qebzgenaratoru();
        qebz.qebzcapet();
    }
}
