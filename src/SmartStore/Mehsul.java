package SmartStore;

public class Mehsul {
    //Mərhələ 1: Məhsulların qeydiyyatı (Inheritance)
    //• Problem: Mağazada həm telefonlar, həm də noutbuklar satılır. Hər ikisinin də adı və
    //qiyməti var. Əgər hər ikisi üçün ayrı-ayrılıqda eyni kodları yazsaq, proqramımız çox
    //uzanar.
    //• Həll (Tapşırıq): 1. Yeni bir Mehsul (Parent) sinfi yaratın. İçinə hər məhsulda olan
    //ortaq xüsusiyyətləri qoyub: String ad və double qiymet. 2. Telefon adlı bir sinif
    //(Child) yaratın və Mehsul sinfindən extends edin. Buna yalnız telefona aid olan əlavə
    //bir xüsusiyyət qoyun : int batareyaHecmi;. 3. Noutbuk adlı başqa bir sinif (Child)
    //yaradın, onu da Mehsul-dan extends edin. Buna da yalnız noutbuka aid olan int
    //ram;xüsusiyyətini qoyun.
    //PDF
    String ad;
    double qiymet;
    int endirimfaizi;
    public Mehsul(String ad, double qiymet){
        this.ad=ad;
        this.qiymet=qiymet;
        this.endirimfaizi=0;
    }
    //• Problem: Mağazaya yeni məhsul daxil ediləndə anbardar bəzən sadəcə məhsulun
    //adını və qiymətini sistemə girir. Amma bəzən də məhsul kampaniyada olur, yəni ad,
    //qiymət və əlavə olaraq endirim faizi də daxil edilməlidir. Proqram hər iki vəziyyəti
    //çökmədən qəbul etməlidir. Eyni class-da fərqli parametrlərlə birdən çox constructor
    //yaradaraq bu problemi həll edə bilərik.
    //• Həll (Tapşırıq): Mehsul sinfinin daxilində int endirimFaizi; adlı bir dəyişən də əlavə
    //edin və 2 fərqli konstruktor yazin:
    //1. İki parametrli: Yalnız (String ad, double qiymet) qəbul edən konstruktor.
    //Burada endirimFaizi avtomatik 0 qəbul edilsin.
    //2. Üç parametrli: (String ad, double qiymet, int endirimFaizi) qəbul edən
    //konstruktor.
    public Mehsul(String ad,double qiymet,int endirimfaizi){
        this.ad=ad;
        this.qiymet=qiymet;
        this.endirimfaizi=endirimfaizi;
    }

}
