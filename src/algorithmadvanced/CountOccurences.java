package algorithmadvanced;

import java.util.Scanner;

public class CountOccurences {
    //Tapşırıq 21 | Class: CountOccurrences
    //Bir int array verilir. İstifadəçidən bir ədəd daxil etməsini istəyin.
    //Bu ədədin array-də neçə dəfə təkrarlandığını tapın.
    //Məsələn: [3, 5, 3, 7, 3] array-ində 3 ədədi 3 dəfə var.
    public static void main(String[] args) {
        int[] arr={3,4,4,6,6,5,6};
        Scanner u=new Scanner(System.in);
        int num=u.nextInt();
        int count=0;
        for (int i=0;i< arr.length;i++) {
            if (num == arr[i]) {
                count++;
            }
        }
        System.out.println(count);
    }
}
