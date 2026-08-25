package DeliveryManagementSystem;

public class MotoCatdirilma extends Catdirilma {
    // //2. Child class-lar
    //    //Üç class yazın: VeloCatdirilma, MotoCatdirilma, AvtoCatdirilma. Hər biri Catdirilma-nı
    //    //extend etsin və bu iki method-u @Overrideilə override etsin:
    //    //qiymetHesabla():
    //    //• Velo: BAZA_QIYMET + mesafeKm * 0.5
    //    //• Moto: BAZA_QIYMET + mesafeKm * 1.0
    //    //• Avto: BAZA_QIYMET + mesafeKm * 1.5
    //    //catdirilmaMuddeti(): hər biri öz sürətinə görə dəqiqə hesablasın və çap etsin:
    //    //• Velo: 15 km/saat
    //    //• Moto: 40 km/saat
    //    //• Avto: 60 km/saat
    //    //Düstur: müddət (dəqiqə) = mesafeKm / suret * 60
    public MotoCatdirilma(String kuryeradi,double mesafeKm){
        super(kuryeradi,mesafeKm);

    }
    @Override
    public double qiymetHesabla(){
        return BAZA_QIYMET+mesafeKm*1.0;
    }
    @Override
    public void catdirilmaMuddeti(){
        double muddet=mesafeKm/40*60;
        System.out.println(muddet);
    }
}
