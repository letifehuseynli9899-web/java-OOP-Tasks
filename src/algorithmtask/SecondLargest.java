package algorithmtask;

public class SecondLargest {
    //Bir massivdə ən böyük ikinci ədədi tapın. Massivi tam sort etmədən, bir dəfə gəzərək
    //tapmağa çalışın.
    public static void main(String[] args) {
        int[] a={3,4,5,6,7,8,9};
        int max=0;
        int second=0;
        for(int i=0;i<a.length;i++){
            if(a[i]>max){
                second=max;
                max=a[i];
            }
        }
        System.out.println(second);
    }


}
