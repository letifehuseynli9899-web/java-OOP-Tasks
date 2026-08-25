package SmartStore;

public class Qebzgenaratoru {
    //Mərhələ 5: Çekin çap edilməsi (StringBuilder)
    //• Problem: Müştərinin çeki formalaşanda oraya mağaza adı, məhsul, qiymət, tarix və s.
    //ard-arda əlavə olunur. Əgər bunu adi String ilə (+ işarəsi) etsək, yaddaşda lazımsız
    //yerə hər əlavədə yeni bir obyekt yaranacaq. Çoxlu alış-veriş olan günlərdə sistem
    //donacaq.
    //• Həll (Tapşırıq): Bir QebzGeneratoru sinfi yaradın.
    //1. İçində bir StringBuilder obyekti yaradln.
    //2. append() metodu ilə ard-arda məlumatları daxil edin: "Qəbz: ", "iPhone 15", "
    //- 2000 AZN".
    //3. Sonda obyekti konsola çap edin.
    public void qebzcapet(){
        StringBuilder u=new StringBuilder();
        u.append("Qebz: ");
        u.append("Iphone 15: ");
        u.append("-2000 AZN: ");
        System.out.println(u);
    }
}
