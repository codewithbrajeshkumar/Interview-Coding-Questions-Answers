package factoryMethod.employee;

public class WebDeveloper implements Employee{
    @Override
    public int getSalary() {
        System.out.println("Getting for Salary Web Developer");
        return 5000;
    }
}
