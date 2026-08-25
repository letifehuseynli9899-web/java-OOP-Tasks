package algorithmadvanced;

public class UppercaseCounter {
    //Tapşırıq 15 | Class: UppercaseCounter
    //Bir mətndə böyük və kiçik hərflərin sayını ayrı-ayrılıqda tapın.
    //Character.isUpperCase və Character.isLowerCase metodlarından istifadə edin.
    //Hər iki nəticəni çap edin.
    public static void main(String[] args) {
        String text="Java Muellimimiz cox Yaxsidir";
        int uppercasecount=0;
        int lowercasecount=0;
        for (int i=0;i<text.length();i++){
            char ch=text.charAt(i);
            if (Character.isUpperCase(ch)){
                uppercasecount++;
            } else if (Character.isLowerCase(ch)) {
                lowercasecount++;
            }

        }
        System.out.println("boyuk "+uppercasecount);
        System.out.println("kicik "+lowercasecount);
    }
}
