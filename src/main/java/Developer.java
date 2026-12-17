
public class Developer extends Employee {

    public Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculatePay() {
        return getSalary() + 5000;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Developer");
    }
}
