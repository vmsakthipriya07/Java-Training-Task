class Guest {
    String guestName;
    String phoneNumber;
    Guest(String guestName, String phoneNumber) {
        this.guestName = guestName;
        this.phoneNumber = phoneNumber;
    }
    void displayDetails() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Phone: " + phoneNumber);
    }
}
class RoomBooking extends Guest {
    int roomNumber;
    int numberOfDays;
    int pricePerDay;
    RoomBooking(String name, String phone, int roomNumber,
                int numberOfDays, int pricePerDay) {
        super(name, phone);
        this.roomNumber = roomNumber;
        this.numberOfDays = numberOfDays;
        this.pricePerDay = pricePerDay;
    }
    @Override
    void displayDetails() {
         System.out.println("----- Room Booking Details -----");
         super.displayDetails();
         System.out.println("Room Number: " + roomNumber);
         System.out.println("Number of Days: " + numberOfDays);
         System.out.println("Room Bill: " + (numberOfDays * pricePerDay));
    }
}
class FoodGuest extends Guest {
    int numberOfItems;
    int foodBill;
    FoodGuest(String name, String phone,
              int numberOfItems, int foodBill) {
        super(name, phone);
        this.numberOfItems = numberOfItems;
        this.foodBill = foodBill;
    }
    @Override
    void displayDetails() {
        System.out.println("----- Food Bill Details -----");
        super.displayDetails();
        System.out.println("Food Items: " + numberOfItems);
        System.out.println("Food Bill: " + foodBill);
    }
}
public class Hotel {
    public static void main(String[] args) {
        RoomBooking guest1 = new RoomBooking(
            "Arun", "9876543210", 101, 2, 2000
        );
        FoodGuest guest2 = new FoodGuest(
            "Kumar", "9876543211", 3, 750
        );
        guest1.displayDetails();
        System.out.println();
        guest2.displayDetails();
    }
}
