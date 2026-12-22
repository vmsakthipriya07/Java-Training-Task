class Employee {
    private String EmployeeName;
    private int BasicSalary;
    private int Hra;
    private int Allowance;
    private int Deduction;
    Employee() {
        EmployeeName = "";
        BasicSalary = 0;
        Hra = 0;
        Allowance = 0;
        Deduction = 0;
    }
    Employee(String EmployeeName, int BasicSalary,
             int Hra, int Allowance, int Deduction) {
        this.EmployeeName = EmployeeName;
        this.BasicSalary = BasicSalary;
        this.Hra = Hra;
        this.Allowance = Allowance;
        this.Deduction = Deduction;
    }
    int getBasicSalary() {
        return BasicSalary;
    }
    int getHra() {
        return Hra;
    }
    int getAllowance() {
        return Allowance;
    }
    int getDeduction() {
        return Deduction;
    }
    String getEmployeeName() {
        return EmployeeName;
    }
    void display() {
        System.out.println("Employee Name: " + EmployeeName);
        System.out.println("Basic Salary: " + BasicSalary);
        System.out.println("HRA: " + Hra);
        System.out.println("Allowance: " + Allowance);
        System.out.println("Deduction: " + Deduction);
    }
}
public class EmployeeSalary {
    public static void main(String[] args) {
        Employee e1 = new Employee("Arun", 20000, 5000, 3000, 2000);
        Employee e2 = new Employee("Bala", 25000, 6000, 4000, 3000);
        Employee e3 = new Employee("Ravi", 18000, 4000, 2000, 1000);
        Employee e4 = new Employee("Kumar", 30000, 7000, 5000, 4000);
        int s1 = e1.getBasicSalary() + e1.getHra()
                + e1.getAllowance() - e1.getDeduction();
        int s2 = e2.getBasicSalary() + e2.getHra()
                + e2.getAllowance() - e2.getDeduction();
        int s3 = e3.getBasicSalary() + e3.getHra()
                + e3.getAllowance() - e3.getDeduction();
        int s4 = e4.getBasicSalary() + e4.getHra()
                + e4.getAllowance() - e4.getDeduction();
        e1.display();
        System.out.println("Net Salary: " + s1);
        System.out.println("------------------");
        e2.display();
        System.out.println("Net Salary: " + s2);
        System.out.println("------------------");
        e3.display();
        System.out.println("Net Salary: " + s3);
        System.out.println("------------------");
        e4.display();
        System.out.println("Net Salary: " + s4);
        int highest = s1;
        String highestName = e1.getEmployeeName();
        if(s2 > highest) {
            highest = s2;
            highestName = e2.getEmployeeName();
        }
        if(s3 > highest) {
            highest = s3;
            highestName = e3.getEmployeeName();
        }
        if(s4 > highest) {
            highest = s4;
            highestName = e4.getEmployeeName();
        }
        System.out.println("Highest Salary Employee: " + highestName);
        System.out.println("Highest Net Salary: " + highest);
        int lowest = s1;
        String lowestName = e1.getEmployeeName();
        if(s2 < lowest) {
            lowest = s2;
            lowestName = e2.getEmployeeName();
        }
        if(s3 < lowest) {
            lowest = s3;
            lowestName = e3.getEmployeeName();
        }
        if(s4 < lowest) {
            lowest = s4;
            lowestName = e4.getEmployeeName();
        }
        System.out.println("Lowest Salary Employee: " + lowestName);        
        System.out.println("Lowest Net Salary: " + lowest);         
        int totalSalary = s1 + s2 + s3 + s4;
        System.out.println("Company Total Net Salary: " + totalSalary);
    }
}
