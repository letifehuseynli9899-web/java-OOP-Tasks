package algorithmadvanced;

public class ArrayAverage {
    //Tapşırıq 17 | Class: ArrayAverage
    //Bir int array verilir (dəyərləri özünüz təyin edin).
    //Array elementlərinin ədədi ortasını hesablayın.
    //Ortadan böyük olan elementləri ayrıca çap edin.
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,8};
        double sum=0;
        for (int i=0;i< arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum/ arr.length);
    }
}
