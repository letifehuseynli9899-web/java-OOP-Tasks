package SmartStore;

public class Telefon extends Mehsul {
    int batareyaHecmi;
    public Telefon(String ad,double qiymet,int batareyaHecmi){
        super(ad,qiymet);
        this.batareyaHecmi=batareyaHecmi;
    }
    public Telefon(String ad,double qiymet,int batareyaHecmi,int endirimfaizi){
        super(ad,qiymet,endirimfaizi);                 //super ???  Bu sətir Product class-ının constructorunu çağırır.
        this.batareyaHecmi=batareyaHecmi;
    }
}
