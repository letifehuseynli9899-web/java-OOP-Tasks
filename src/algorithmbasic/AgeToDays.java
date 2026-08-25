package algorithmbasic;

import java.util.Scanner;

public class AgeToDays {
    //Tapşırıq 2 | Class: AgeToDays
    //Yaşı günlərə çevirin.
    //Məsələn: 43 yaş neçə gündür? (1 il = 365 gün olaraq hesablayın)
    //Nəticəni ekranda çap edin.
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        int age=u.nextInt();
        int day=365*age;
        System.out.println("Age "+age);
        System.out.println("Day "+day);
    }
}
