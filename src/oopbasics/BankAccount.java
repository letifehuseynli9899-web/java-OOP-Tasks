package oopbasics;

public class BankAccount {
    //BankAccount class-ı yarat.
    //Field-lər: accountHolder (String), balance (double). Hər ikisi private olsun.
    //Getter və setter method-ları yaz.
    //setBalance method-unda validation qoy: balance 0-dan aşağı ola bilməz. Mənfi dəyər verilsə
    //&quot;Balans mənfi ola bilməz!&quot; çap etsin.
    //deposit(double amount) method-u yaz: balance-ı artırsın. amount 0-dan böyük olmalıdır.
    //withdraw(double amount) method-u yaz: balance-dan çıxsın. Əgər balans çəkilən məbləğdən
    //azdırsa, &quot;Kifayət qədər balans yoxdur!&quot; çap etsin.
    //Main class-ında obyekt yarat və sına:
    //- Düzgün deposit (məsələn, 500 əlavə et)
    //- Düzgün withdraw (məsələn, 200 çıx)
    //- Balansdan çox withdraw (məsələn, 5000 çıxmağa çalış)
    //- Mənfi balance set etmə (məsələn, setBalance(-100))
    private String accountHolder;
    private double balance;

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void setBalance(double balance) {
        if (balance>=0){
            this.balance=balance;
        }
        else{
            System.out.println("Balans mənfi ola bilməz");
        }
    }
    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println(amount+" AZN elave olundu");
        }
        else{
            System.out.println("Meblegi duzgun daxil edin");
        }
    }
    public void withdraw(double amount){
        if (amount>balance){
            System.out.println("kifayet qeder balans yoxdur");
        }
        else {
            balance-=amount;
            System.out.println(amount+ " AZN cixildi");
        }
    }
}
