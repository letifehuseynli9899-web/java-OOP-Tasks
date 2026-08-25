package SmartStore;

public class Sifaris {
    //Mərhələ 4: Sistemin açılması və sifariş ID-si (Blocks)
    //• Problem: Proqram ilk dəfə işə düşəndə mağazanın adı və basic məlumatları 1 dəfə
    //yüklənməlidir. Daha sonra isə sistemdə hər yeni sifariş (obyekt) yarananda həmin
    //sifarişə xüsusi bir Sifariş nömrəsi (ID) verilməlidir.
    //• Həll (Tapşırıq): Sifaris adlı bir sinif yarat.
    //1. Static Blok: Sinfin daxilində bir static blok yaradın. İçinə "---
    //SMARTSTORE SİSTEMİ İŞƏ DÜŞDÜ ---" çap edin. (Bu yalnız proqram
    //açılanda bir dəfə işləyəcək).
    //2. Instance Blok: Bir instance blok yaratın. İçinə "Yeni sifariş təsdiqləndi,
    //barkod generasiya olunur..." yazın. Hər dəfə class-dan obyekt yaradılan zaman
    //avtomatik işləyəcək.
    static {
        System.out.println("--- SMARTSTORE SİSTEMİ İŞƏ DÜŞDÜ ---" );
    }
    {
        System.out.println("Yeni sifariş təsdiqləndi, barkod generasiya olunur...");
    }
}
