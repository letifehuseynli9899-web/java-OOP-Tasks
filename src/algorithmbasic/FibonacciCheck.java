package algorithmbasic;

import java.util.Scanner;

public class FibonacciCheck {
    public static void main(String[] args) {
        //Tapşırıq 8 | Class: FibonacciCheck
        //İstifadəçidən daxil edilən ədədin Fibonacci sayı olub-olmadığını yoxlayan proqram yazın.
        //Fibonacci sayıları: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, ...
        //Hər növbəti say özündən əvvəlki iki sayının cəmi ilə əldə olunur.
        //Scanner istifadə edin.
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        int a=0;
        int b=1;
        boolean tapildi=false;
        while (a<=num){

            if (a==num){
                tapildi=true;
                break;
            }

            int c=a+b;
            a=b;
            b=c;
        }
        if (tapildi){
            System.out.println("fibanocci ededidir ");
        }
        else {
            System.out.println("fibanocci deyil");
        }
    }
}
