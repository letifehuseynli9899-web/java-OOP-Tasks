package ManageBusiness;

public class CompanyCar extends Vehicle implements Fuelable{
    //class-ı həm Vehicle, həm Fuelable olsun, ElectricCar isə həm Vehicle,
    // həm Electric olsun. Main-də iki işçi və iki nəqliyyat yaradıb hər iki method-u çağırın.
    @Override
    public void start(){
        System.out.println("sirket masini isledi");
    }
    @Override
    public void refuel(){
        System.out.println("benzin doldurudu");
    }
}
