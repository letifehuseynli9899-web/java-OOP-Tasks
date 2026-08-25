package ExceptionHandling;

import java.util.Scanner;

public class DivisionExceptions {
    public static void main(String[] args) {
        //Istifadeciden iki eded alin ve birincini ikinciye bolun. Iki fərqli xeta ola biler: herf daxil
        //etmek (NumberFormatException) ve sifira bolmek (ArithmeticException). Her birini ayrica catch
        //blokunda fərqli mesajla idare etin
        try{
            Scanner u=new Scanner(System.in);
            int number1= u.nextInt();
            int number2=u.nextInt();
            System.out.println(number1/number2);
        }catch(NumberFormatException e){
            System.out.println("Yalniz reqem daxil edilmelidir");
        }catch(ArithmeticException e){
            System.out.println("0 bolmek olmaz");
        } catch(Exception e) {
            System.out.println("Gozlenilmez xeta");
        }
    }
}
