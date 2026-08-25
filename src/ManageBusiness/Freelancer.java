package ManageBusiness;

public class Freelancer extends Employee implements Taxable{
    public Freelancer(String name){
        super(name);
    }
    @Override
    public double calculateSalary(){
        return 1200;
    }
    @Override
    public double calculateTax(){
        return calculateSalary()*2;
    }
}
