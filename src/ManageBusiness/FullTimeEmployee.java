package ManageBusiness;

public class FullTimeEmployee extends Employee implements Taxable{
    public FullTimeEmployee(String name){
        super(name);
    }
    @Override
    public double calculateSalary(){
        return 1000;
    }
    @Override
    public double calculateTax(){
        return calculateSalary()*0.5;
    }
}
