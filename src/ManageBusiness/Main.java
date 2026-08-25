package ManageBusiness;

public class Main {
    //Main-də iki işçi və iki nəqliyyat yaradıb hər iki method-u çağırın.
    public static void main(String[] args) {
        FullTimeEmployee n1= new FullTimeEmployee("Ali");
        Freelancer n2= new Freelancer("Murad");
        n1.printInfo();
        System.out.println(n1.calculateSalary());
        System.out.println(n1.calculateTax());
        n2.printInfo();
        System.out.println(n2.calculateSalary());
        System.out.println(n2.calculateTax());
        System.out.println();
        CompanyCar car=new CompanyCar();
        car.start();
        car.refuel();
        System.out.println();
        ElectricCar car2=new ElectricCar();
        car2.start();
        car2.refuel();
    }

}
