import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private double basicSalary;
    private double bonus;

    public void setDetails(int id, String name, double basicSalary, double bonus) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    public double calculateTotalSalary() {
        return basicSalary + bonus;
    }

    public void displayInfo() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + (long) basicSalary);
        System.out.println("Bonus: " + (long) bonus);
        System.out.println("Total Salary: " + (long) calculateTotalSalary());
    }
}

public class EmployeeSalaryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine().trim();
        double basicSalary = sc.nextDouble();
        double bonus = sc.nextDouble();

        Employee emp = new Employee();
        emp.setDetails(id, name, basicSalary, bonus);
        emp.displayInfo();
        sc.close();
    }
}
