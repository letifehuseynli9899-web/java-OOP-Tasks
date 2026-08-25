package algorithmadvanced;

import java.util.Scanner;

public class DigitCounter {
    //Tapşırıq 9 | Class: DigitCounter
    //İstifadəçidən daxil edilən ədədin neçə rəqəmli olduğunu loop ilə tapın.
    //String-ə çevirmək qadağandır, / operatorundan istifadə edin.
    //Məsələn: 45690 - 5 rəqəmli
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        int count=0;
        while (num>0){
            num=num/10;
            count+=1;
        }
        System.out.println(count);
    }
}
