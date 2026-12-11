import java.util.Scanner;
public class EmployeeSalary {
    void calculateSalary(int basicSalary) {
        System.out.println("Employee Salary: " + basicSalary);
    }
    void calculateSalary(int basicSalary, int bonus) {
        System.out.println("Manager Salary: " + (basicSalary + bonus));
    }
    void calculateSalary(int basicSalary, double allowance) {
        System.out.println("Developer Salary: " + (basicSalary + allowance));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeSalary e = new EmployeeSalary();
        System.out.print("Enter basic salary: ");
        int salary = sc.nextInt();
        System.out.print("Enter manager bonus: ");
        int bonus = sc.nextInt();
        System.out.print("Enter developer allowance: ");
        double allowance = sc.nextDouble();
        System.out.println("\nSalary Details:");
        e.calculateSalary(salary);
        e.calculateSalary(salary, bonus);
        e.calculateSalary(salary, allowance);
        sc.close();
    }
}
