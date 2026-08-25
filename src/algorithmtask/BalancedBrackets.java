package algorithmtask;

import java.util.Scanner;
import java.util.Stack;

public class BalancedBrackets {
    //Bir sətirdə açılan və bağlanan mötərizələr var, məsələn "(()())". Mötərizələrin balanslı olub-
    //olmadığını yoxlayın. Yəni hər açılana bir bağlanan uyğun gəlsin və sıra pozulmasın.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        int count = 0;
        for (int i = 0; i < n.length(); i++) {
            if (n.charAt(i) == '(') {
                count++;
            } else if (n.charAt(i) == ')') {
                count--;
            }
            if (count < 0) {
                break;
            }
        }if(count==0){
            System.out.println("Balanslidir");
        }else{
            System.out.println("Balanali deyil");
        }
    }
}
