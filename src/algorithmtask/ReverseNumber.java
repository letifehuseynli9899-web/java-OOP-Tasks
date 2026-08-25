package algorithmtask;

import java.util.Scanner;

public class ReverseNumber {
    //İstifadəçidən bir tam ədəd alın və onu tərsinə çevirib çap edin. Məsələn 1234 verilirsə 4321
    //çıxsın. Sətrə çevirmədən, yalnız riyaziyyatla, qalıq və bölmə ilə edin.
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String reverse=" ";
        while (n>0){
            int a=n%10;
            n=n/10;
            reverse=reverse+a;

        }
        System.out.println(reverse);
    }
}
