package algorithmbasic;

import java.util.Scanner;

public class DivisionAndModulus {
    public static void main(String[] args) {
        //Tapşırıq 14 | Class: DivisionAndModulus
        //İstifadəçidən iki ədəd daxil etməsini istəyin.
        //Bu iki ədədin həm tam bölməsini (a / b), həm də modulunu (a % b) tapın.
        //Hər iki nəticəni ayrı-ayrı çap edin.
        //Scanner istifadə edin.
        Scanner u=new Scanner(System.in);
        int num1=u.nextInt();
        int num2=u.nextInt();
        if (num1>num2){
            int bol=num1/num2;
            int mod=num1%num2;
            System.out.println("Tam bölməsi "+bol);
            System.out.println("Modulu "+mod);
        }
        
    }
}
