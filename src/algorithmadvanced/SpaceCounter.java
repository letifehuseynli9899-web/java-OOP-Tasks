package algorithmadvanced;

public class SpaceCounter {
    //Tapşırıq 13 | Class: SpaceCounter
    //Bir cümlə dəyişəndə saxlanılır.
    //Cümlədəki boşluqların sayını tapın və bunun əsasında sözlərin sayını hesablayın.
    //Məsələn: &quot;java muellimimiz cox yaxsidir&quot; -3 boşluq, 4 söz
    public static void main(String[] args) {
        String text="java muellimimiz cox yaxsidir";
        int count=0;
        for (int i=0;i<text.length();i++){
            if (text.charAt(i)==' '){
                count++;
            }
        }
        System.out.println("Bosluq sayi "+count);
        System.out.println("Soz sayi "+(count+1));


    }
}
