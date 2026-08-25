package algorithmbasic;

public class ArrayEvenStats {
    public static void main(String[] args) {
        //Tapşırıq 9 | Class: ArrayEvenStats
        //Bir int array verilir (dəyərləri özünüz təyin edin).
        //Bu array-dəki bütün cüt ədədlərin cəmini və cüt ədədlərin sayını tapın.
        //Hər iki nəticəni çap edin.
        int[] arr = {1, 2, 3, 4, 5, 6};
        int sum=0;
        int count=0;
        for (int i=0;i<arr.length;i++){
            if (arr[i]%2==0){
                sum+=arr[i];
                count++;
            }
        }
        System.out.println("Cut ededlerin sayi "+count);
        System.out.println("Cut ededlerin cemi "+sum);
    }
}
