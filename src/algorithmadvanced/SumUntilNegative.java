package algorithmadvanced;

import java.util.Scanner;

public class SumUntilNegative {
    //Tapşırıq 5 | Class: SumUntilNegative
    //İstifadəçi mənfi ədəd daxil edənə qədər ədədləri qəbul edin və cəmini hesablayın.
    //Mənfi ədəd daxil edildikdə proqram dayansın və cəmi çap etsin.
    //while loop və Scanner istifadə edin.
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        int num=0;
        int sum=0;
        System.out.println("Ededleri daxil edin ");
        while (num >=0){
            num=u.nextInt();

            if (num>=0){
                sum+=num;
            }

        }
        System.out.println("Ededlerin cemi "+sum);
    }
}
