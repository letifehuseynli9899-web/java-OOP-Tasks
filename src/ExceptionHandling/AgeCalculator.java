package ExceptionHandling;

import java.util.Scanner;

public class AgeCalculator {
    //Istifadeciden yasini alin ve "Novbeti il sen X yasinda olacaqsan" cap etin. Herf daxil edilse
    //xeta mesaji cixsin. finally blokunda "Proqram bitdi" yazin gorun.
    public static void main(String[] args) {
        try {
            Scanner u= new Scanner(System.in);
            int number=u.nextInt();
            System.out.println("Novbeti il sen "+ number+ " yasinda olacaqqsan");
        } catch (NumberFormatException e) {
            System.out.println("Xeta");

        }finally {
            System.out.println("Proqram bitdi");
        }
    }
}
