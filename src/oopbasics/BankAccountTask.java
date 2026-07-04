package oopbasics;

public class BankAccountTask {
    //    //Main class-ında obyekt yarat və sına:
    //    //- Düzgün deposit (məsələn, 500 əlavə et)
    //    //- Düzgün withdraw (məsələn, 200 çıx)
    //    //- Balansdan çox withdraw (məsələn, 5000 çıxmağa çalış)
    //    //- Mənfi balance set etmə (məsələn, setBalance(-100))
    public static void main(String[] args) {
        BankAccount s=new BankAccount();
        s.setAccountHolder("Latifa Huseynli");
        s.setBalance(2000);
        s.deposit(500);
        System.out.println("balans " +s.getBalance());
        s.withdraw(200);
        System.out.println("balans "+ s.getBalance());
        s.withdraw(5000);
        s.withdraw(-100);
    }
}
