package algorithmadvanced;

public class SecondLargest {
    //Tapşırıq 18 | Class: SecondLargest
    //Bir int array verilir (dəyərləri özünüz təyin edin).
    //Array-dəki ikinci ən böyük ədədi tapın.
    //Sort istifadə etmək qadağandır, loop ilə həll edin.
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,8};
        int max=0;
        int max2=0;
        for (int i=0;i<arr.length;i++){
            if (max<arr[i]){
                max2=max;
                max=arr[i];
            }
        }
        System.out.println(max2);
    }
}
