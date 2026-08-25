package algorithmtask;

public class DublicateNumber {
    //Bir massivdə bütün ədədlər fərqlidir, yalnız biri iki dəfə təkrarlanıb. Həmin təkrarlanan ədədi
    //tapın.
    public static void main(String[] args) {
        int[] array={2,3,4,5,6,6,7,8,9};
        for (int i=0;i<array.length-1;i++){
            if (array[i]==array[i+1]){
                System.out.println(array[i]);
            }
        }
    }
}
