class Employee {

    String name;
    double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
class Manager extends Employee {
    Manager(String name, double salary) {
        super(name, salary);
    }
    void show() {
        System.out.println("Manager Details:");
        display();
    }
}
class Developer extends Employee {
    Developer(String name, double salary) {
        super(name, salary);
    }
    void show() {
        System.out.println("Developer Details:");
        display();
    }
}
public class EmployeeInheritance {
    public static void main(String[] args) {
        Manager m = new Manager("Dipto Roy", 50000);
        Developer d = new Developer("Arpon chowdury", 35000);
        m.show();
        System.out.println();
        d.show();
    }
}
