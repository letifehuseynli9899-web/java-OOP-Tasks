package algorithmbasic;

public class ArrayRange {
    public static void main(String[] args) {
        //Tapşırıq 16 | Class: ArrayRange
        //Bir int array verilir (dəyərləri özünüz təyin edin).
        //Array-dəki ən böyük və ən kiçik ədədləri tapın.
        //Bu iki ədədin fərqini hesablayın (ən böyük - ən kiçik) və çap edin.
        int[] arr={1,2,3,4,5,6};
        int min=arr[0];
        int max=arr[0];
        for (int i=0;i< arr.length;i++){
            if (arr[i]<min){
                min=arr[i];
            }
            if (arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(min);
        System.out.println(max);
    }
}
