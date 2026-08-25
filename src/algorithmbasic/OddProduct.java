package algorithmbasic;

public class OddProduct {
    public static void main(String[] args) {
        //Tapşırıq 4 | Class: OddProduct
        //17-ə qədər tək ədədləri bir-birinə vurun.
        //Tək ədədlər: 1, 3, 5, 7, 9, 11, 13, 15, 17
        //Nəticəni (hasilini) çap edin.
        int p=1;
        for (int i=1;i<=17;i+=2){
            p*=i;
        }
        System.out.println("Product "+p);
    }
}
