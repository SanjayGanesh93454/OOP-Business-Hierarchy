
public class Manager extends Employee {

    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculatePay() {
        return getSalary() + 10000;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Manager");
    }
}
