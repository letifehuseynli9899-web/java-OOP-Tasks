package algorithmadvanced;

public class SumOfTwoArrays {
    //Tapşırıq 22 | Class: SumOfTwoArrays
    //Eyni ölçülü iki int array verilir.
    //Uyğun indekslərdəki elementləri toplayıb üçüncü array-ə yazın.
    //Məsələn: [1, 2, 3] + [4, 5, 6] = [5, 7, 9]
    public static void main(String[] args) {
        int[] arr1={1,2,3};
        int[] arr2={4,5,6};
        int[] sum=new int[arr1.length];
        for (int i=0;i< arr1.length;i++){
            sum[i]=arr1[i]+arr2[i];
        }
        for (int i=0;i< arr1.length;i++){
            System.out.println(sum[i]+" ");
        }
    }
}
