package algorithmtask;

public class MinimumCoins {
    //Sizə bir məbləğ verilir, məsələn 87 qəpik. Əlinizdə 50, 20, 10, 5 və 1 qəpiklik pullar var. Bu
    //məbləği ən az pul sayı ilə necə ödəyərsiniz, hansı puldan neçə dənə lazımdır, hesablayıb
    //yazın.
    public static void main(String[] args) {
        int balance=87;
        int[] a={50,20,10,5,1};
        for(int i=0;i<a.length;i++){
            int count = balance / a[i];
            if (count > 0) {
                System.out.println(a[i] + " qəpik: " + count);
            }

            balance = balance%a[i];

        }
    }
}
