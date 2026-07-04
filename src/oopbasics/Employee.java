package oopbasics;

public class Employee {
    //Employee class-ı yarat.
    //Field-lər: name (String), department (String), salary (double). Hamısı private.
    //Parametrli constructor yaz ki, hər üç field-i qəbul etsin.
    //Constructor-da validation qoy: salary 400-dən az ola bilməz (minimum əmək haqqı). Əgər
    //azdırsa, avtomatik 400 təyin etsin və xəbərdarlıq çap etsin.
    //Getter method-ları yaz (hər üç field üçün).
    //Setter yalnız salary üçün yaz, onda da eyni validation olsun (400-dən az ola bilməz).
    //raiseSalary(double percent) method-u yaz: maaşı verilən faizlə artırsın. Məsələn, percent = 10
    //olarsa, maaş 10% artmalıdır.
    //Main class-ında:
    //- 3 Employee obyekti yarat (birinin salary-si 400-dən az olsun ki, validation işləsin)
    //- Birinin maaşını raiseSalary ilə 15% artır
    //- Birinin maaşını setSalary ilə 300 etməyə çalış
    //- Hər birinin məlumatlarını çap et
    private String name;
    private String department;
    private double salary;
    public Employee(String name,String department,double salary) {
        if (salary < 400) {
            this.salary = 400;
            System.out.println("400 den az ola bilmez");
        } else {
            this.salary = salary;
        }
    }

    public String getDepartment() {
        return department;
    }
    public String getName(){
        return name;
    }
    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 400) {
            this.salary = 400;
            System.out.println("400 den az ola bilmez");
        } else {
            this.salary = salary;
        }
    }
    public void raiseSalary(double percent){
        salary+=salary*percent/100;
    }
}
