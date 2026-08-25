package algorithmadvanced;

public class MultiplesOfSeven {
    public static void main(String[] args) {
        //Tapşırıq 4 | Class: MultiplesOfSeven
        //100 ilə 200 arasında 7-yə bölünən ədədləri ekrana çıxarın və neçə dənə olduğunu sayın.
        //Loop istifadə edin.
        for (int i=100;i<=200;i++){
            if (i%7==0){
                System.out.println(i);
            }
        }
    }
}
