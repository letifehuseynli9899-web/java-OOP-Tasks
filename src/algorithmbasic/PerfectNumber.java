package algorithmbasic;

import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        //Tapşırıq 7 | Class: PerfectNumber
        //
        //İstifadəçidən daxil edilən ədədin mükəmməl ədəd olub-olmadığını yoxlayan proqram yazın.
        //Mükəmməl ədəd: özündən başqa bütün bölənlərinin cəmi özünə bərabər olan ədəddir.
        //Məsələn: 6-nın bölənləri 1, 2, 3-dür. 1+2+3=6, deməli 6 mükəmməl ədəddir.
        //Scanner istifadə edin.
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        int sum=0;
        for (int i=1;i<num;i++){
            if (num%i==0){
                sum+=i;

            }
        }
        if (sum==num){
            System.out.println("Mukemmel ededdir");
        }
        else {
            System.out.println("Mukemmel eded deyil");
        }
    }
}
