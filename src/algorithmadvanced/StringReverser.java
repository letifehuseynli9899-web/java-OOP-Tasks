package algorithmadvanced;

import java.util.Scanner;

public class StringReverser {
    //Tapşırıq 14 | Class: StringReverser
    //İstifadəçidən daxil edilən mətni loop ilə tərsinə çevirin.
    //StringBuilder.reverse istifadə etmək qadağandır.
    //Məsələn: &quot;salam&quot; - &quot;malas&quot;
    public static void main(String[] args) {
        Scanner u=new Scanner(System.in);
        String word=u.nextLine();
        for (int i=word.length()-1;i>=0;i--){
            System.out.println(word.charAt(i));

        }
    }
}
