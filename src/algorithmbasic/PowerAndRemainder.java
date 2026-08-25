package algorithmbasic;

import java.util.Scanner;

public class PowerAndRemainder {
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        int power=(int)Math.pow(num,5);
        int remainder=num % 3;
        System.out.println("power "+power);
        System.out.println("remainder "+ remainder);

    }
    //Tapşırıq 1 | Class: PowerAndRemainder
    //num dəyişənində iki rəqəmli ədəd saxlanılır. Bu ədədin:
    //- Beşinci dərəcə qüvvətə qaldırılmış vəziyyətini tapın.
    //- 3-ə bölünmədən qalan qalığını tapın.
    //Hər iki nəticəni ayrı-ayrı çap edin.


}
