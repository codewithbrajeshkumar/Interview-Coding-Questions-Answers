package factoryMethod.employee;

public class AndroidDeveloper implements Employee {

    @Override
    public int getSalary() {
        System.out.println("Getting salary for Android Developer");
        return 1000;
    }
}
