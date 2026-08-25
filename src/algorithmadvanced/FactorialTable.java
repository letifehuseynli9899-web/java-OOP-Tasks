package algorithmadvanced;

public class FactorialTable {
    //Tapşırıq 6 | Class: FactorialTable
    //1-dən 8-ə qədər hər ədədin faktorialını ayrı sətirdə çap edin.
    //Məsələn: &quot;5! = 120&quot;
    //Nested loop və ya köməkçi dəyişən istifadə edin.
    public static void main(String[] args) {

        for (int i=1;i<=8;i++){
            int p=1;
            for (int j=1;j<=i;j++){
                p=p*j;
            }
            System.out.println(p);
        }
    }
}
