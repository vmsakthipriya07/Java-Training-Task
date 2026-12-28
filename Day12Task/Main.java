package Day12Task;

interface Payment {
    void pay(double amount);
    void displayDetails();
}
abstract class Bank {
    private String accountHolder;
    private double balance;
    public Bank(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
    public double getBalance() {
        return balance;
    }
    public void deductAmount(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Payment Successful!");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }
    abstract void bankDetails();
}
class UpiPayment extends Bank implements Payment {
    public UpiPayment(String name, double balance) {
        super(name, balance);
    }
    @Override
    public void pay(double amount) {
        System.out.println("\nUPI Payment");
        deductAmount(amount);
    }
    @Override
    public void displayDetails() {
        System.out.println("Account Holder: " + getAccountHolder());
    }
    @Override
    void bankDetails() {
        System.out.println("Payment Mode: UPI");
    }
}
class CreditCardPayment extends Bank implements Payment {
    public CreditCardPayment(String name, double balance) {
        super(name, balance);
    }
    @Override
    public void pay(double amount) {
        System.out.println("\nCredit Card Payment");
        deductAmount(amount);
    }
    @Override
    public void displayDetails() {
        System.out.println("Account Holder: " + getAccountHolder());
    }
    @Override
    void bankDetails() {
        System.out.println("Payment Mode: Credit Card");
    }
}
class DebitCardPayment extends Bank implements Payment {
    public DebitCardPayment(String name, double balance) {
        super(name, balance);
    }
    @Override
    public void pay(double amount) {
        System.out.println("\nDebit Card Payment");
        deductAmount(amount);
    }
    @Override
    public void displayDetails() {
        System.out.println("Account Holder: " + getAccountHolder());
    }
    @Override
    void bankDetails() {
        System.out.println("Payment Mode: Debit Card");
    }
}
public class Main {
    public static void main(String[] args) {
        Payment p;
        UpiPayment upi = new UpiPayment("Arun", 10000);
        p = upi;
        p.displayDetails();
        upi.bankDetails();
        p.pay(2000);

        CreditCardPayment credit =
            new CreditCardPayment("Kumar", 20000);
        p = credit;
        p.displayDetails();
        credit.bankDetails();
        p.pay(5000);

        DebitCardPayment debit =
            new DebitCardPayment("Priya", 15000);
        p = debit;
        p.displayDetails();
        debit.bankDetails();
        p.pay(3000);
    }
}
