package DeliveryManagementSystem;

public final class SifarisQebulu {
    //3. Overloading: SifarisQebulu class-ı
    //Ayrıca SifarisQebulu class-ı yazın və içində sifarisYarat() method-unu 3 dəfə overload edin:
    //• sifarisYarat(Catdirilma c) - sadəcə "Sifariş qəbul olundu" çap etsin və
    //c.melumatGoster() çağırsın
    //• sifarisYarat(Catdirilma c, String qeyd) - əlavə olaraq müştərinin qeydini də çap etsin
    //• sifarisYarat(Catdirilma c, String qeyd, boolean tecili) - təcili sifarişdirsə qiymətin
    //üzərinə 3 AZN əlavə olunduğunu bildirən mesaj da çap etsin
    public void sifarisYarat(Catdirilma c){
        System.out.println("Sifariş qəbul olundu");
        c.melumatGoster();
    }
    public void sifarisYarat(Catdirilma c, String qeyd){
        System.out.println("Sifariş qəbul olundu");
        c.melumatGoster();
        System.out.println("Qeyd "+qeyd);
    }
    public void sifarisYarat(Catdirilma c, String qeyd, boolean tecili){
        System.out.println("Sifariş qəbul olundu");
        c.melumatGoster();
        if (tecili){
            System.out.println("Tecili sifareisdir qiymetin uzerine 3 AZN elave olundu");
        }
    }
}
