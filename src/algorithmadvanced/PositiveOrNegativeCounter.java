package algorithmadvanced;

public class PositiveOrNegativeCounter {
    //Tapşırıq 23 | Class: PositiveNegativeCounter
    //Bir int array verilir (müsbət və mənfi ədədlər qarışıq olsun).
    //Müsbət, mənfi və sıfır olan elementlərin sayını ayrı-ayrılıqda tapın.
    //Hər üç nəticəni çap edin.
    public static void main(String[] args) {
        int[] arr={3,4,5,-4,-3,-7,0,5,0,-4,8};
        int positivecount=0;
        int negativecount=0;
        int zerocount=0;
        for (int i=0;i< arr.length;i++){
            if (arr[i]>0){
                positivecount++;
            } else if (arr[i]<0) {
                negativecount++;
            }else{
                zerocount++;
            }
        }
        System.out.println("Musbet ededlerin sayi "+positivecount);
        System.out.println("Menfi ededlerin sayi "+negativecount);
        System.out.println("0 sayi "+zerocount);
    }
}
