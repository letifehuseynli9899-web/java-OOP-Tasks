package algorithmadvanced;

public class VowelCounter {
    //Tapşırıq 11 | Class: VowelCounter
    //Bir mətn dəyişəndə saxlanılır.
    //Mətndəki sait hərflərin (a, e, i, o, u) sayını tapın və çap edin.
    //charAt və loop istifadə edin.
    public static void main(String[] args) {
        String text="Hello World";
        int count=0;
        for (int i=0;i<text.length();i++){
            char u=text.charAt(i);
            if(u=='a'||u=='o'||u=='e'||u=='i'||u=='u'||u=='A'||u=='E'||u=='I'||u=='O'||u=='U'){
                count++;
            }
        }
        System.out.println("Saitlerin sayi "+ count);
    }
}
