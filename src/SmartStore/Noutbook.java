package SmartStore;

public class Noutbook extends Mehsul {
    int ram;
    public Noutbook(String ad,double qiymet,int ram){
        super(ad,qiymet);
        this.ram=ram;
    }
    public Noutbook(String ad,double qiymet,int ram,int endirimfaizi){
        super(ad,qiymet,endirimfaizi);
        this.ram=ram;
    }

}
