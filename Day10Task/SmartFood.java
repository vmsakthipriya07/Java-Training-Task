
class Subscription {
    private String customerName;
    private int numberOfDays;
    private int pricePerDay;
    private String planType;
   
    public Subscription(String customerName) {
        this.customerName = customerName;
        this.numberOfDays = 7;
        this.pricePerDay = 100;
        this.planType = "Default";
    }
    
    public Subscription(String customerName, int numberOfDays) {
        this.customerName = customerName;
        this.numberOfDays = numberOfDays;
        this.pricePerDay = 90;
        this.planType = "Default";
    }
    
    public Subscription(String customerName, int numberOfDays,
                        String planType) {
        this.customerName = customerName;
        this.numberOfDays = numberOfDays;
        this.planType = planType;

        if (planType.equalsIgnoreCase("Basic")) {
            this.pricePerDay = 80;
        } else if (planType.equalsIgnoreCase("Premium")) {
            this.pricePerDay = 120;
        }
    }
    
    public int calculateAmount() {
        int total = numberOfDays * pricePerDay;

        if (numberOfDays > 15) {
            total = total - (total * 10 / 100);
        }

        return total;
    }
   
    public String getCustomerName() {
        return customerName;
    }

    // Display details
    public void display() {
        System.out.println(customerName + ": " + calculateAmount());
    }
}

public class SmartFood {
    public static void main(String[] args) {
        Subscription s1 = new Subscription("Arun");
        Subscription s2 = new Subscription("Meera", 10);
        Subscription s3 = new Subscription("Ravi", 20, "Premium");
        s1.display();
        s2.display();
        s3.display();
        
        Subscription highest = s1;

        if (s2.calculateAmount() > highest.calculateAmount()) {
            highest = s2;
        }

        if (s3.calculateAmount() > highest.calculateAmount()) {
            highest = s3;
        }

        System.out.println("\nHighest Payer: "
                + highest.getCustomerName());
    }
}
