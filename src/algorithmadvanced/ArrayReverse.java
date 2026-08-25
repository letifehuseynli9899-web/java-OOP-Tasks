package algorithmadvanced;

public class ArrayReverse {
    //Tapşırıq 20 | Class: ArrayReverse
    //Bir int array verilir (dəyərləri özünüz təyin edin).
    //Array elementlərini əks sıra ilə yeni bir array-ə köçürün.
    //Hər iki array-i çap edin.
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,8,9};
        int[] reverse=new int[arr.length];
        for (int i=0;i< arr.length;i++){
            reverse[i]= arr[arr.length-1-i];
        }
        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i] + " ");
        }
    }
}
