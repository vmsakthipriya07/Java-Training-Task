class Passenger {
    private String passengerName;
    private int baggageWeight;
    private String travelClass;
   
    public Passenger(String passengerName) {
        this.passengerName = passengerName;
        this.baggageWeight = 15;
        this.travelClass = "Economy";
    }
    
    public Passenger(String passengerName, int baggageWeight) {
        this.passengerName = passengerName;
        this.baggageWeight = baggageWeight;
        this.travelClass = "Economy";
    }
   
    public Passenger(String passengerName, int baggageWeight,
                     String travelClass) {
        this.passengerName = passengerName;
        this.baggageWeight = baggageWeight;
        this.travelClass = travelClass;
    }
    
    public int calculateFee() {
        int freeWeight;
        int chargePerKg;

        if (travelClass.equalsIgnoreCase("Economy")) {
            freeWeight = 15;
            chargePerKg = 200;
        } else {
            freeWeight = 25;
            chargePerKg = 100;
        }

        if (baggageWeight > freeWeight) {
            return (baggageWeight - freeWeight) * chargePerKg;
        }

        return 0;
    }
   
    public void display() {
        System.out.println(passengerName + ": " + calculateFee());
    }
}

public class Airport {
    public static void main(String[] args) {
        Passenger p1 = new Passenger("Arun");
        Passenger p2 = new Passenger("Meera", 20);
        Passenger p3 = new Passenger("Ravi", 30, "Business");
        p1.display();
        p2.display();
        p3.display();
    }
}
