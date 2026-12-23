import java.util.Scanner;
abstract class Employee {
    private String employeeName;
    private String employeeId;
    private int basicSalary;
    public Employee(String employeeName, String employeeId, int basicSalary) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
    }
    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public int getBasicSalary() {
        return basicSalary;
    }

    public abstract int calculateSalary();

    public abstract void displayDetails();
}

class Developer extends Employee {
    private int technicalAllowance;
    public Developer(String name, String id, int salary,
                     int technicalAllowance) {
        super(name, id, salary);
        this.technicalAllowance = technicalAllowance;
    }

    public int getTechnicalAllowance() {
        return technicalAllowance;
    }

    public int calculateDeveloperSalary() {
        return getBasicSalary() + technicalAllowance;
    }

    @Override
    public int calculateSalary() {
        throw new UnsupportedOperationException("Unimplemented method 'calculateSalary'");
    }

    @Override
    public void displayDetails() {
        throw new UnsupportedOperationException("Unimplemented method 'displayDetails'");
    }
}

class JavaDeveloper extends Developer {

    private String skillLevel;
    private int javaBonus;

    public JavaDeveloper(String name, String id, int salary,
                         int allowance, String skillLevel, int javaBonus) {

        super(name, id, salary, allowance);
        this.skillLevel = skillLevel;
        this.javaBonus = javaBonus;
    }

    @Override
    public int calculateSalary() {
        return calculateDeveloperSalary() + javaBonus;
    }

    @Override
    public void displayDetails() {

        System.out.println("Employee Name: " + getEmployeeName());
        System.out.println("Employee ID: " + getEmployeeId());
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Technical Allowance: " + getTechnicalAllowance());
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Java Bonus: " + javaBonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class PythonDeveloper extends Developer {

    private String skillLevel;
    private int pythonBonus;

    public PythonDeveloper(String name, String id, int salary,
                           int allowance, String skillLevel, int pythonBonus) {

        super(name, id, salary, allowance);
        this.skillLevel = skillLevel;
        this.pythonBonus = pythonBonus;
    }

    @Override
    public int calculateSalary() {
        return calculateDeveloperSalary() + pythonBonus;
    }

    @Override
    public void displayDetails() {

        System.out.println("Employee Name: " + getEmployeeName());
        System.out.println("Employee ID: " + getEmployeeId());
        System.out.println("Role: Python Developer");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Technical Allowance: " + getTechnicalAllowance());
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Python Bonus: " + pythonBonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class Manager extends Employee {

    private int managementAllowance;

    public Manager(String name, String id, int salary,
                   int managementAllowance) {

        super(name, id, salary);
        this.managementAllowance = managementAllowance;
    }

    @Override
    public int calculateSalary() {
        return getBasicSalary() + managementAllowance;
    }

    @Override
    public void displayDetails() {

        System.out.println("Employee Name: " + getEmployeeName());
        System.out.println("Employee ID: " + getEmployeeId());
        System.out.println("Role: Manager");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Management Allowance: " + managementAllowance);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String role = sc.nextLine();

        String name = sc.nextLine();
        String id = sc.nextLine();
        int salary = Integer.parseInt(sc.nextLine());

        Employee emp = null;

        if (role.equalsIgnoreCase("JavaDeveloper")) {

            int allowance = Integer.parseInt(sc.nextLine());
            String skill = sc.nextLine();
            int bonus = Integer.parseInt(sc.nextLine());

            emp = new JavaDeveloper(name, id, salary,
                                    allowance, skill, bonus);
        }

        else if (role.equalsIgnoreCase("PythonDeveloper")) {

            int allowance = Integer.parseInt(sc.nextLine());
            String skill = sc.nextLine();
            int bonus = Integer.parseInt(sc.nextLine());

            emp = new PythonDeveloper(name, id, salary,
                                      allowance, skill, bonus);
        }

        else if (role.equalsIgnoreCase("Manager")) {

            int allowance = Integer.parseInt(sc.nextLine());

            emp = new Manager(name, id, salary, allowance);
        }

        else {
            System.out.println("Invalid Employee Role");
        }

        if (emp != null) {
            emp.displayDetails();
        }

        sc.close();
    }
}
