package ManageBusiness;
abstract class Employee {
    //Işçilər, onların maaşı, vergisi və şirkət nəqliyyat parkı bir sistemə birləşsin.
    //Əvvəlcə Employee abstract class-ı yaradın, içində name field-i, hazır printInfo() method-u və
    //abstract calculateSalary() method-u olsun. Sonra Taxable interface-i
    //yaradın, calculateTax() method-u ilə. İndi FullTimeEmployee və Freelancer class-larını yazın
    //ki, hər ikisi həm Employee-dən extends etsin, həm Taxable-ı implement etsin, amma maaşı
    //və vergini fərqli hesablasınlar.
    //Növbəti hissədə şirkət nəqliyyatını əlavə edin. Vehicle abstract class-ı yaradın, start() abstract
    //method-u olsun. Electricinterface-ində charge(), Fuelable interface-ində refuel() method-u
    //olsun. CompanyCar class-ı həm Vehicle, həm Fuelable olsun, ElectricCar isə həm Vehicle,
    //həm Electric olsun. Main-də iki işçi və iki nəqliyyat yaradıb hər iki method-u çağırın.
    protected String name;
    public Employee(String name){
        this.name=name;
    }
    public void printInfo(){
        System.out.println("isci "+name);
    }
    abstract double calculateSalary();
}
