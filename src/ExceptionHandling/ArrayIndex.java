package ExceptionHandling;

import java.util.Scanner;

public class ArrayIndex {
    public static void main(String[] args) {
        //int[] massiv = {10, 20, 30, 40, 50} yaratin. Istifadeciden bir indeks alin ve o indeksdeki elementi
        //cap etin. Eger indeks massivin hududundan
        //kenardadirsa ArrayIndexOutOfBoundsException tutulsun ve "Bele indeks yoxdur" mesaji cixsin.
        try{
            int[] massiv = {10, 20, 30, 40, 50};
            Scanner u=new Scanner(System.in);
            int index=u.nextInt();
            System.out.println(massiv[index]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Bele index yoxdur");
        } catch (Exception e) {
            System.out.println("gozlenilmez xeta");
        }
    }
}
