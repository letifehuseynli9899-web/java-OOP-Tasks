package algorithmtask;

public class PrimeNumber {
    //Verilmiş ədədin sadə ədəd olub-olmadığını yoxlayın.
    public static void main(String[] args) {
        int number=20;
        int count=0;
        for (int i=2;i<=number;i++){
            if (number%i==0){
                count++;
            }
        }
        if (count==0){
            System.out.println("Sade ededdir");
        }else{
            System.out.println("Sade eded deyil");
        }
    }
}
