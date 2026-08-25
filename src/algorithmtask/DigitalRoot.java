package algorithmtask;

import java.util.Scanner;

public class DigitalRoot {
    //Bir ədədin rəqəmlərini toplayın, nəticə yenə çox rəqəmlidirsə yenidən toplayın, ta ki bir
    //rəqəmli ədəd qalsın. Məsələn 9875 üçün 9+8+7+5=29, sonra 2+9=11, sonra 1+1=2. Cavab 2.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n>=10) {
            int sum = 0;
            while (n != 0) {
                int a = n % 10;
                n = n / 10;
                sum += a;
            }
            n=sum;

        }
        System.out.println(n);
    }
}
