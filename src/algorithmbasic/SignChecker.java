package algorithmbasic;

import java.util.Scanner;

public class SignChecker {
    public static void main(String[] args) {
        //Tapşırıq 13 | Class: SignChecker
        //İstifadəçidən daxil edilən bir ədədin mənfi, müsbət və ya sıfır olduğunu yoxlayan proqram yazın.
        //if-else istifadə edin.
        //Scanner istifadə edin.
        Scanner u=new Scanner(System.in);
        int num= u.nextInt();
        if (num<0){
            System.out.println("menfi");
        } else if (num>0) {
            System.out.println("musbet");
        }
        else {
            System.out.println("sifir");
        }
    }
}
