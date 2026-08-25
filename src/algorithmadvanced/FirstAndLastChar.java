package algorithmadvanced;

import java.util.Scanner;

public class FirstAndLastChar {
    //Tapşırıq 12 | Class: FirstAndLastChar
    //İstifadəçidən daxil edilən sözün ilk və son hərfinin eyni olub-olmadığını yoxlayın.
    //Məsələn: &quot;kitabk&quot; - eynidir, &quot;salam&quot; - eyni deyil
    //Scanner istifadə edin.
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        String word=u.nextLine();
        char ilk=word.charAt(0);
        char son=word.charAt(word.length()-1);
        if (ilk==son){
            System.out.println("Eynidir");
        }else{
            System.out.println("Eyni deyil");
        }
    }
}
