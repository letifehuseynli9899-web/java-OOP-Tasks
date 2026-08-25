package algorithmadvanced;

import java.util.Scanner;

public class TemperatureConverter {
    //Tapşırıq 10 | Class: TemperatureConverter
    //İstifadəçidən Celsius dərəcəsi daxil etməsini istəyin və Fahrenheit-ə çevirin.
    //Formul: F = C × 9/5 + 32
    //Nəticəni çap edin. Scanner istifadə edin.
    public static void main(String[] args) {
        System.out.println("Derece daxil edin ");
        Scanner u=new Scanner(System.in);
        int degree=u.nextInt();
        int f=degree*9/5+32;
        System.out.println("Cevrilmis hal "+f);
    }
}
