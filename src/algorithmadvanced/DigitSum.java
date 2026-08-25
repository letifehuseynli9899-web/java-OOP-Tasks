package algorithmadvanced;

import java.util.Scanner;

public class DigitSum {
    //Tapşırıq 1 | Class: DigitSum
    //İstifadəçidən daxil edilən ədədin rəqəmlərinin cəmini tapın.
    //% və / operatorlarından istifadə edin.
    //Məsələn: 4728 - 4+7+2+8 = 21
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        int sum=0;
        while(num>0){
            int a=num%10;
            num=num/10;
            sum+=a;
        }
        System.out.println("Ededlerin cemi "+sum);
    }
}
