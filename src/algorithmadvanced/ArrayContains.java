package algorithmadvanced;

import java.util.Scanner;

public class ArrayContains {
    //Tapşırıq 19 | Class: ArrayContains
    //Bir int array verilir. İstifadəçidən bir ədəd daxil etməsini istəyin.
    //Bu ədədin array-də olub-olmadığını yoxlayın.
    //Varsa hansı indeksdə olduğunu, yoxdursa &quot;tapılmadı&quot; mesajını çap edin.
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,8,9};
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        for (int i=0;i< arr.length;i++){
            if(num==arr[i]){
                System.out.println("Index "+i);
            }else{
                System.out.println("Tapilmadi");
            }
        }
    }
}
