package algorithmbasic;

public class WordCounter {
    public static void main(String[] args) {
        //Tapşırıq 12 | Class: WordCounter
        //Bir mətndə verilmiş bir sözün neçə dəfə mövcud olduğunu sayan proqram yazın.
        //Mətn və axtarılan söz dəyişənlərdə saxlanılsın.
        //Nəticəni çap edin. Məsələn: &quot;java çox güclüdür java&quot; mətnində &quot;java&quot; sözü 2 dəfə var.
        String text="java cox gucludur";
        String word="java";
        String[] words=text.split(" ");
        int count=0;
        for (int i=0;i<words.length;i++){
            if (words[i].equals(word)){
                count++;
            }
        }
        System.out.println("sozun sayi "+count);

    }
}
