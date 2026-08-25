package algorithmadvanced;

public class SwapVariables {
    public static void main(String[] args) {
        //Tapşırıq 8 | Class: SwapVariables
        //İki dəyişəndə saxlanılan ədədləri üçüncü dəyişən istifadə etmədən yerlərini dəyişin.
        //Dəyişmədən əvvəl və sonra qiymətləri çap edin.
        int a=3;
        int b=4;
        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println(a);
        System.out.println(b);
    }
}
