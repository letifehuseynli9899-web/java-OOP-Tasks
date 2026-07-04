package oopbasics;

import java.util.Scanner;

public class NumberUtils {
    //Tapşırıq 4 - Wrapper class, boxing, unboxing (NumberUtils)
    //NumberUtils class-ı yarat. Bu class-da aşağıdakı static method-ları yaz:
    //1) isInCacheRange(Integer num) - Verilən Integer dəyərin -128 ilə 127 arasında olub-olmadığını
    //yoxlasın, boolean qaytarsın.
    //2) compareWrappers(Integer a, Integer b) - İki Integer-i həm == ilə, həm .equals() ilə müqayisə
    //etsin. Hər ikisinin nəticəsini ayrı-ayrı çap etsin.

    public static boolean isInCacheRange(Integer s){
        return s>-128 && s<127;
    }

    public static void compareWrappers(Integer a,Integer b){
        System.out.println(a==b);
        System.out.println(a.equals(b));
    }
}
