package algorithmbasic;

import java.util.Scanner;

public class ReverseDigits {
    public static void main(String[] args) {
        //Tapşırıq 17 | Class: ReverseDigits
        //Bir ədədi təsvir edən rəqəmləri loop ilə əks sıra ilə ekrana çıxaran proqram yazın.
        //Məsələn: 4563 ədədi üçün nəticə &quot;3 6 5 4&quot; olmalıdır.
        //Hər rəqəmi ayrı-ayrı çap edin.
        //% və / operatorlarından istifadə edin.
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        while (num>0){
            System.out.println(num%10+" ");
            num=num/10;
        }
    }
}
