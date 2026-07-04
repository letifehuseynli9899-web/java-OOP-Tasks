package oopbasics;

public class EmployeeTask {
    public static void main(String[] args) {
        //    //Main class-ında:
        //    //- 3 Employee obyekti yarat (birinin salary-si 400-dən az olsun ki, validation işləsin)
        //    //- Birinin maaşını raiseSalary ilə 15% artır
        //    //- Birinin maaşını setSalary ilə 300 etməyə çalış
        //    //- Hər birinin məlumatlarını çap et
        Employee s1=new Employee("Latifa","IT",3000);
        Employee s2=new Employee("Nurana","Finance",3500);
        Employee s3=new Employee("Mehemmed","Hr",300);
        s1.raiseSalary(15);
        s2.setSalary(300);
        System.out.println(s1.getName());
        System.out.println(s1.getDepartment());
        System.out.println(s1.getSalary());
        System.out.println();
        System.out.println(s2.getName());
        System.out.println(s2.getDepartment());
        System.out.println(s2.getSalary());
        System.out.println();
        System.out.println(s3.getName());
        System.out.println(s3.getDepartment());
        System.out.println(s3.getSalary());

    }
}



