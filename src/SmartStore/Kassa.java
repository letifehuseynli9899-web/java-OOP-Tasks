package SmartStore;

public class Kassa {
    //Mərhələ 3: Ödənişin hesablanması (Method Overloading)
    //• Problem: Müştərilər ödənişi fərqli yollarla edirlər: bəzisi tam məbləği bir dəfəyə
    //ödəyir, bəzisi isə məbləği aylara (taksitə) bölür. Bizə eyni adda, amma fərqli
    //senarilərdə işləyən vahid bir metod lazımdır. Yəni metodun adı eyni, giriş dəyişənləri
    //fərqli olmalıdır.
    //• Həll (Tapşırıq): Kassa adlı yeni bir sinif yaradln. İçinə odenisHesabla adlı metodu 2
    //cür yazın:
    //1. void odenisHesabla(double mebleg) Bu metod sadəcə ekrana "Tam ödəniş
    //qəbul edildi: " + mebleg + " AZN" yazdırsın.
    //2. void odenisHesabla(double mebleg, int aySayi) Bu metod məbləği aya bölsün
    //və ekrana "Taksitlə ödəniş: Hər ay " + (mebleg / aySayi) + " AZN
    //ödəniləcək" yazdırsın.
    public void odenisHesabla(double mebleg){
        System.out.println("Tam ödəniş qəbul edildi: " + mebleg + " AZN");
    }
    public void odenisHesabla(double mebleg, int aySayi){
        System.out.println("Taksitlə ödəniş: Hər ay " + (mebleg / aySayi) + " AZN ödəniləcək");
    }
}
