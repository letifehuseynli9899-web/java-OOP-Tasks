package DeliveryManagementSystem;

public abstract class Catdirilma {
    //1. Parent class: Catdirilma
    //• Field-lər: kuryerAdi (String), mesafeKm (double)
    //• final double BAZA_QIYMET = 2.0; sabiti olsun (hər çatdırılmanın minimum
    //qiyməti, AZN ilə). Bu dəyişən final olduğu üçün heç yerdə dəyişdirilə bilməməlidir.
    //• qiymetHesabla() method-u: sadəcə BAZA_QIYMET qaytarsın.
    //• melumatGoster() method-u: kuryer adını, məsafəni və qiyməti ekrana çap etsin.
    //• catdirilmaMuddeti() method-u: "Müddət hesablanır..." çap etsin.
    protected String kuryeradi;
    protected double mesafeKm;
    protected final double BAZA_QIYMET=2.0;
    public Catdirilma(String kuryeradi,double mesafeKm){
        this.kuryeradi=kuryeradi;
        this.mesafeKm=mesafeKm;
    }
    public double qiymetHesabla(){
        return BAZA_QIYMET;
    }
    public void melumatGoster(){
        System.out.println(kuryeradi);
        System.out.println(mesafeKm);
        System.out.println(BAZA_QIYMET);
    }


    public void catdirilmaMuddeti(){
        System.out.println("Müddət hesablanır...");
    }
}
