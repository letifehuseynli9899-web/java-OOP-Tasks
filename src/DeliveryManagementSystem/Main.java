package DeliveryManagementSystem;

public class Main {
    //Main method-da:
    //1. Catdirilma tipli bir massiv yaradın və içinə ən azı 4 obyekt qoyun (üç növün qarışığı,
    //məsələn 2 velo, 1 moto, 1 avto), hərəsinə fərqli kuryer adı və məsafə verin.
    //2. Tək bir for dövrü ilə, heç bir if və ya tip yoxlaması olmadan, hər sifarişin
    //melumatGoster() və catdirilmaMuddeti() method-larını çağırın.hər obyekt öz
    //qiymətini və öz müddətini hesablayacaq.
    //3. SifarisQebulu obyekti yaradın və sifarisYarat()-ın hər üç versiyasını fərqli sifarişlərlə
    //çağırın.
    public static void main(String[] args) {
        Catdirilma[] catdirilmalar={
                new VeloCatdirilma("Ali",13),
                new MotoCatdirilma("Murad",14),
                new AvtoCatdirilma("Mehemmed",17),
                new VeloCatdirilma("Huseyn",8)

        };
        for (Catdirilma c:catdirilmalar){
            c.melumatGoster();
            c.catdirilmaMuddeti();
            System.out.println();
        }
        SifarisQebulu sifaris=new SifarisQebulu();
        sifaris.sifarisYarat(catdirilmalar[0]);
        sifaris.sifarisYarat(catdirilmalar[1],"Qapiya getirilsin");
        sifaris.sifarisYarat(catdirilmalar[2],"Zeng edin",true);
    }
}
