import java.util.Scanner;
class BankAccount {
    private String customerName;
    private String accountNumber;
    private int balance;
    public BankAccount(String customerName, String accountNumber, int balance) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        balance = balance + amount;
    }

    public void withdraw(int amount) {
        balance = balance - amount;
    }

    public void displayDetails() {
        System.out.println("Customer: " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class PaymentMethod {

    public void pay(BankAccount account, int amount) {
        System.out.println("Payment Method");
    }
}

class UPIPayment extends PaymentMethod {

    private String upiPin;

    public UPIPayment(String upiPin) {
        this.upiPin = upiPin;
    }

    public void transfer(BankAccount sender,
                         BankAccount receiver,
                         String enteredPin,
                         int amount) {

        if (!upiPin.equals(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
            System.out.println();
            System.out.println("Sender Balance: " + sender.getBalance());
            System.out.println("Receiver Balance: " + receiver.getBalance());
        }

        else if (amount <= 0) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid Amount");
        }

        else if (sender.getBalance() < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance");
            System.out.println();
            System.out.println("Sender Balance: " + sender.getBalance());
            System.out.println("Receiver Balance: " + receiver.getBalance());
        }

        else {
            sender.withdraw(amount);
            receiver.deposit(amount);

            System.out.println("UPI Transaction Successful");
            System.out.println();
            System.out.println("Sender: " + sender.getCustomerName());
            System.out.println("Receiver: " + receiver.getCustomerName());
            System.out.println("Transferred Amount: " + amount);
            System.out.println("Sender Balance: " + sender.getBalance());
            System.out.println("Receiver Balance: " + receiver.getBalance());
        }
    }
}

class DebitCardPayment extends PaymentMethod {

    private String cardNumber;
    private int cvv;

    public DebitCardPayment(String cardNumber, int cvv) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public void pay(BankAccount account, int amount) {

        if (amount > 0 && account.getBalance() >= amount) {
            account.withdraw(amount);

            System.out.println("Debit Card Payment Successful");
            System.out.println("Customer: " + account.getCustomerName());
            System.out.println("Amount: " + amount);
            System.out.println("Remaining Balance: " + account.getBalance());
        }

        else {
            System.out.println("Debit Card Payment Failed");
        }
    }
}

public class Bank {
        public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name1 = sc.nextLine();
        String acc1 = sc.nextLine();
        int balance1 = sc.nextInt();
        String pin1 = sc.next();

        String name2 = sc.next();
        String acc2 = sc.next();
        int balance2 = sc.nextInt();
        String pin2 = sc.next();

        String enteredPin = sc.next();
        int amount = sc.nextInt();

        BankAccount customer1 =
            new BankAccount(name1, acc1, balance1);

        BankAccount customer2 =
            new BankAccount(name2, acc2, balance2);

        UPIPayment upi = new UPIPayment(pin1);

        upi.transfer(customer1, customer2, enteredPin, amount);

        sc.close();
    }
}
