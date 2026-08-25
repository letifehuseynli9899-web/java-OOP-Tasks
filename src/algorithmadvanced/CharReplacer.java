package algorithmadvanced;

public class CharReplacer {
    //Tapşırıq 16 | Class: CharReplacer
    //Bir mətndə bütün &quot;a&quot; hərflərini &quot;@&quot; simvolu ilə əvəz edin.
    //replace metodu istifadə etmədən, loop ilə həll edin.
    //Məsələn: &quot;salam alma&quot; - &quot;s@l@m @lm@&quot;
    public static void main(String[] args) {
        String text="salam alma";
        String replace=" ";
        for (int i=0;i<text.length();i++){
            char ch=text.charAt(i);
            if (ch=='a'){
                replace+="@";
            }else{
                replace+=ch;
            }
        }
        System.out.println(replace);
    }
}
