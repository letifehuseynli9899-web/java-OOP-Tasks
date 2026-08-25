package algorithmbasic;

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        //Tapşırıq 10 | Class: PalindromeCheck
        //İstifadəçidən daxil edilən mətnin palindrom olub-olmadığını yoxlayan proqram yazın.
        //Palindrom: mətnin normal və tərs sırasının eyni olmasıdır.
        //Məsələn: &quot;aba&quot;, &quot;madam&quot;, &quot;level&quot; palindromdur.
        //Scanner istifadə edin.
        Scanner u=new Scanner(System.in);
        String s=u.nextLine();
        String reverse=" ";
        for (int i=0;i<=s.length();i--){
            reverse+=s.charAt(i);

        }
        if (s.equals(reverse)){
            System.out.println("polindrom ededdir");
        }
        else {
            System.out.println("polindrom eded deyil");
        }
    }
}
