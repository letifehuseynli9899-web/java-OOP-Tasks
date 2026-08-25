package ExceptionHandling;

import java.util.Scanner;

public class DivideByHundred {
    public static void main(String[] args) {
        //Istifadeciden bir eded alin ve onu 100-e bolun, neticeni cap etin. Eger istifadeci reqem
        //evezine herf yazarsa "Yalniz reqem daxil edin" mesaji cixsin, proqram crash olmasin.

        try{
            Scanner u= new Scanner(System.in);
            int number=u.nextInt();
            System.out.println(number/100);
        } catch (NumberFormatException e) {
            System.out.println("Yalniz reqem daxil edilmelidir ");
        }
    }
}
