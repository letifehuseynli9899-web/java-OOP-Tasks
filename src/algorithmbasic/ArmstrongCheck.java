package algorithmbasic;

import java.util.Scanner;

public class ArmstrongCheck {
    public static void main(String[] args) {
        //Tapşırıq 11 | Class: ArmstrongCheck
        //İstifadəçidən daxil edilən ədədin Armstrong ədəd olub-olmadığını yoxlayan proqram yazın.
        //Armstrong ədəd: öz rəqəmlərinin kübü cəmi özünə bərabər olan ədəddir.
        //Məsələn: 153 = 1³ + 5³ + 3³ = 1 + 125 + 27 = 153
        //Scanner istifadə edin.
        Scanner u=new Scanner(System.in);
        System.out.println("eded daxil edin");
        int num= u.nextInt();
        int orginal=num;
        int temp=num;
        int count=0;
        while (temp>0){
            temp=temp/10;
            count++;
        }
        temp=num;
        int sum=0;
        while (temp>0){
            int qaliq=temp%10;
            sum+=Math.pow(qaliq,count);
            temp=temp/10;
        }
        if (sum==orginal){
            System.out.println("Armstrong");
        }
        else{
            System.out.println("deyl");
        }


    }
}