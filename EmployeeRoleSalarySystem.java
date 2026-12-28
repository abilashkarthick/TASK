import java.util.Scanner;

class RoleEmployee {
    protected int id;
    protected String name;
    protected double basicSalary;

    public RoleEmployee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends RoleEmployee {
    public Developer(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }

    @Override
    public double calculateSalary() {
        return basicSalary * 1.20;
    }
}

class Manager extends RoleEmployee {
    public Manager(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }

    @Override
    public double calculateSalary() {
        return basicSalary * 1.40;
    }
}

public class EmployeeRoleSalarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String role = sc.nextLine().trim();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine().trim();
        double basic = sc.nextDouble();

        RoleEmployee emp = role.equalsIgnoreCase("Manager")
                ? new Manager(id, name, basic)
                : new Developer(id, name, basic);

        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Total Salary: " + emp.calculateSalary());
        sc.close();
    }
}
