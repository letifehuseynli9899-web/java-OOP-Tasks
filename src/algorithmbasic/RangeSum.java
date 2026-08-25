package algorithmbasic;

public class RangeSum {
    public static void main(String[] args) {
        //Tapşırıq 5 | Class: RangeSum
        //17 ilə 30 arasındakı ədədlərin cəmini tapın.
        //Ancaq 19 və 20 istisna olmalıdır, yəni 19 və 20 ədədləri cəmə daxil edilməsin.
        //Loop və if istifadə edin.
        int sum=0;
        for (int i=17;i<=30;i++){
            if (i!=19||i!=20){
                sum+=i;
            }
        }
        System.out.println("Sum "+sum);
    }
}
