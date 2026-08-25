package algorithmadvanced;

import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        //Tapşırıq 3 | Class: PrimeCheck
        //İstifadəçidən daxil edilən ədədin sadə ədəd olub-olmadığını yoxlayın.
        //Scanner istifadə edin.
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        int count=0;
        for (int i=1;i<=num;i++){
            if (num%i==0){
                count=+1;
            }
        }
        if (count==0){
            System.out.println("Sade ededdir");
        }
        else {
            System.out.println("Murekkeb ededdir");
        }
    }
}
