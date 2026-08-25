package algorithmbasic;

public class EvenSum {
    public static void main(String[] args) {
        //Tapşırıq 3 | Class: EvenSum
        //50-ə kimi (50 daxil olmaqla) cüt ədədlərin cəmini tapın.
        //Cüt ədədlər: 2, 4, 6, 8, ... 50
        //Loop istifadə edin.
        int sum=0;
        for (int i=2;i<=50; i+=2){
            sum+=i;
        }
        System.out.println("Sum "+sum);
    }
}
