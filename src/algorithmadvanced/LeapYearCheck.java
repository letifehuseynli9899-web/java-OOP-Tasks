package algorithmadvanced;

import java.util.Scanner;

public class LeapYearCheck {
    //Tapşırıq 24 | Class: LeapYearCheck
    //İstifadəçidən il daxil etməsini istəyin və uzun il (leap year) olub-olmadığını yoxlayın.
    //Qayda: il 4-ə bölünürsə uzun ildir, amma 100-ə bölünüb 400-ə bölünmürsə uzun il deyil.
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        int year=u.nextInt();
        if ((year%4==0&&year%100!=0)||year%400==0){
            System.out.println("Uzun ildir");
        } else {
            System.out.println("Uzun il deyil");

        }
    }

}
