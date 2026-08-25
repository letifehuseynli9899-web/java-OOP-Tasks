package algorithmadvanced;

import java.util.Scanner;

public class CountDivisors {
    //Tapşırıq 2 | Class: CountDivisors
    //İstifadəçidən daxil edilən ədədin bütün bölənlərini ekrana çıxarın və sayını hesablayın.
    //Məsələn: 12 - bölənlər: 1, 2, 3, 4, 6, 12, sayı: 6
    public static void main(String[] args) {
        Scanner u = new Scanner(System.in);
        int num = u.nextInt();
        int count=0;
        System.out.println("Ededler ");
        for (int i=1;i<num;i++){
            if (num%i==0){
                count+=1;
                System.out.println(i);
            }

        }
        System.out.println();
        System.out.println("Ededlerin sayi "+count);
    }
}
