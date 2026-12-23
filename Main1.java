import java.util.Scanner;
class Employee {
    String name, id;
    double salary;
    Employee(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Basic Salary: " + salary);
    }
}
class Developer extends Employee {
    double allowance;
    Developer(String n, String i, double s, double a) {
        super(n, i, s);
        allowance = a;
    }
    double calculateSalary() {
        return salary + allowance;
    }
}
class JavaDeveloper extends Developer {
    String skill;
    double bonus;
    JavaDeveloper(String n, String i, double s, double a,
                  String skill, double bonus) {
        super(n, i, s, a);
        this.skill = skill;
        this.bonus = bonus;
    }
    void display() {
        super.display();
        System.out.println("Role: Java Developer");
        System.out.println("Technical Allowance: " + allowance);
        System.out.println("Skill Level: " + skill);
        System.out.println("Java Bonus: " + bonus);
        System.out.println("Total Salary: " + (calculateSalary() + bonus));
    }
}
class PythonDeveloper extends Developer {
    double bonus;
    PythonDeveloper(String n, String i, double s, double a, double b) {
        super(n, i, s, a);
        bonus = b;
    }
    void display() {
        super.display();
        System.out.println("Role: Python Developer");
        System.out.println("Technical Allowance: " + allowance);
        System.out.println("Python Bonus: " + bonus);
        System.out.println("Total Salary: " + (calculateSalary() + bonus));
    }
}
class Manager extends Employee {
    double allowance;
    Manager(String n, String i, double s, double a) {
        super(n, i, s);
        allowance = a;
    }
    void display() {
        super.display();
        System.out.println("Role: Manager");
        System.out.println("Management Allowance: " + allowance);
        System.out.println("Total Salary: " + (salary + allowance));
    }
}
public class Main1 {    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Role: ");
        String role = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();
        if (name.trim().isEmpty() || id.trim().isEmpty()
                || salary < 10000 || salary > 500000) {
            System.out.println("Invalid Details");
            sc.close();
            return;
        }
        if (role.equalsIgnoreCase("JavaDeveloper")) {
            System.out.print("Enter Technical Allowance: ");
            double a = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Skill Level: ");
            String skill = sc.nextLine();
            System.out.print("Enter Java Bonus: ");
            double b = sc.nextDouble();
            if (a < 0 || b < 0 || b > 50000) {
                System.out.println("Invalid Allowance or Bonus");
            } else {
                JavaDeveloper j = new JavaDeveloper(
                    name, id, salary, a, skill, b);
                j.display();
            }
        }
        else if (role.equalsIgnoreCase("PythonDeveloper")) {
            System.out.print("Enter Technical Allowance: ");
            double a = sc.nextDouble();
            System.out.print("Enter Python Bonus: ");
            double b = sc.nextDouble();
            if (a < 0 || b < 0 || b > 50000) {
                System.out.println("Invalid Allowance or Bonus");
            } else {
                PythonDeveloper p = new PythonDeveloper(
                    name, id, salary, a, b);
                p.display();
            }
        }
        else if (role.equalsIgnoreCase("Manager")) {
            System.out.print("Enter Management Allowance: ");
            double a = sc.nextDouble();
            if (a < 0) {
                System.out.println("Invalid Allowance");
            } else {
                Manager m = new Manager(name, id, salary, a);
                m.display();
            }
        }
        else {
            System.out.println("Invalid Role");
        }
        sc.close();
    }
}
