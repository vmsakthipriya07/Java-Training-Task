class Student {
    private String StudentName;
    private String Route;
    private int Distance;
    private int MonthlyFee;
    private int Months;

    Student() {
        StudentName = "";
        Route = "";
        Distance = 0;
        MonthlyFee = 0;
        Months = 0;
    }

    Student(String StudentName, String Route,
            int Distance, int MonthlyFee, int Months) {

        this.StudentName = StudentName;
        this.Route = Route;
        this.Distance = Distance;
        this.MonthlyFee = MonthlyFee;
        this.Months = Months;
    }

    String getStudentName() {
        return StudentName;
    }

    String getRoute() {
        return Route;
    }

    int getDistance() {
        return Distance;
    }

    int getMonthlyFee() {
        return MonthlyFee;
    }

    int getMonths() {
        return Months;
    }
   
    void display() {

        System.out.println("Student Name: " + StudentName);
        System.out.println("Route: " + Route);
        System.out.println("Distance: " + Distance + " KM");
        System.out.println("Monthly Fee: " + MonthlyFee);
        System.out.println("Travel Months: " + Months);
    }
}

public class TransportationBill {
    public static void main(String[] args) {
        Student s1 = new Student("Arun", "Sivakasi", 20, 1000, 6);
        Student s2 = new Student("Bala", "Madurai", 10, 800, 5);
        Student s3 = new Student("Ravi", "Virudhunagar", 18, 1200, 4);
        Student s4 = new Student("Kumar", "Sattur", 25, 1500, 6);

        int f1 = s1.getMonthlyFee() * s1.getMonths();
        int f2 = s2.getMonthlyFee() * s2.getMonths();
        int f3 = s3.getMonthlyFee() * s3.getMonths();
        int f4 = s4.getMonthlyFee() * s4.getMonths();
        
        if(s1.getDistance() > 15) {
            f1 = f1 + (f1 * 10 / 100);
        }

        if(s2.getDistance() > 15) {
            f2 = f2 + (f2 * 10 / 100);
        }

        if(s3.getDistance() > 15) {
            f3 = f3 + (f3 * 10 / 100);
        }

        if(s4.getDistance() > 15) {
            f4 = f4 + (f4 * 10 / 100);
        }

        System.out.println("STUDENT TRANSPORTATION BILL");
        s1.display();
        System.out.println("Total Fee: " + f1);
        System.out.println("----------------------");

        s2.display();
        System.out.println("Total Fee: " + f2);
        System.out.println("----------------------");

        s3.display();
        System.out.println("Total Fee: " + f3);
        System.out.println("----------------------");

        s4.display();
        System.out.println("Total Fee: " + f4);
        System.out.println("----------------------");
       
        int highest = f1;
        String highestName = s1.getStudentName();

        if(f2 > highest) {
            highest = f2;
            highestName = s2.getStudentName();
        }

        if(f3 > highest) {
            highest = f3;
            highestName = s3.getStudentName();
        }

        if(f4 > highest) {
            highest = f4;
            highestName = s4.getStudentName();
        }

        System.out.println("Highest Fee Paying Student: " + highestName);
        System.out.println("Highest Transport Fee: " + highest);
    }
}
