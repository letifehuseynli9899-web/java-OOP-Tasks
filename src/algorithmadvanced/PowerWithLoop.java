package algorithmadvanced;

import java.util.Scanner;

public class PowerWithLoop {
    //Tapşırıq 7 | Class: PowerWithLoop
    //İstifadəçidən əsas (a) və qüvvət (n) daxil etməsini istəyin.
    //Math.pow istifadə etmədən, loop ilə a^n qiymətini hesablayın.
    //Məsələn: a=3, n=4 - 81
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        int n=u.nextInt();
        int a= u.nextInt();
        System.out.println("quvveti "+Math.pow(a,n));
        
    }

}
