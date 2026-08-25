package algorithmadvanced;

public class MinIndexFinder {
    //Tapşırıq 25 | Class: MinIndexFinder
    //Bir int array verilir (dəyərləri özünüz təyin edin).
    //Ən kiçik elementin özünü yox, hansı indeksdə yerləşdiyini tapın.
    //Əgər ən kiçik element bir neçə dəfə təkrarlanırsa, ilk indeksi çap edin.
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,8};
        int min=0;
        for (int i=0;i<arr.length;i++){
            if (arr[min]>arr[i]){
                min=i;
            }
        }
        System.out.println("Minimum ededin indexi "+min);
    }
}
