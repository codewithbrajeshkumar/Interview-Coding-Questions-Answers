package factoryMethod.employee;

public class DeveloperClient {
    public static void main(String[] args) {

        Employee employee1 = EmployeeFactory.getEmployee("ANDROID DEVELOPER");
        Employee employee2 = EmployeeFactory.getEmployee("WEB DEVELOPER");
        System.out.println(employee1.getSalary());
        System.out.println(employee2.getSalary());

    }
}
