
public class Main {
    public static void main(String[] args) {

        Employee[] employees = {
                new Manager("Sanjay", 50000),
                new Developer("Arun", 40000)
        };

        for (Employee emp : employees) {
            System.out.println("Name: " + emp.getName());
            emp.displayRole();
            System.out.println("Salary: " + emp.getSalary());
            System.out.println("Total Pay: " + emp.calculatePay());
            System.out.println();
        }
    }
}
