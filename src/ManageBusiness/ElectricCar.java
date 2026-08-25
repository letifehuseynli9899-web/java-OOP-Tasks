package ManageBusiness;

public class ElectricCar extends Vehicle implements Fuelable{
    @Override
    public void start(){
        System.out.println("sirket masini isledi");
    }
    @Override
    public void refuel() {
        System.out.println("Enerji doldurudu");
    }
}
