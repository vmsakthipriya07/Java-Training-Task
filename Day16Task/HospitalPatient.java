import java.util.Scanner;
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head = null;

    // Emergency Registration - Insert at Beginning
    void insertFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        System.out.println("Emergency Patient Registered Successfully");
    }

    // Normal Registration - Insert at End
    void insertLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        }
        else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }
        System.out.println("Patient Registered Successfully");
    }

    // Patient Discharge - Delete by Value
    void delete(int data) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.data == data) {
            head = head.next;

            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != data) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Patient Not Found");
        }
        else {
            temp.next = temp.next.next;

            System.out.println("Patient Discharged Successfully");
        }
    }

    // Search Patient and Display Position
    void search(int data) {

        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;
        int position = 1;

        while (temp != null) {
            if (temp.data == data) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + data);
                System.out.println("Queue Position: " + position);

                return;
            }
            temp = temp.next;
            position++;
        }

        System.out.println("Patient Not Found");
    }

    // Display Patient Queue
    void display() {

        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;

        System.out.println("Current Patient Queue:");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}

public class HospitalPatient {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        int choice, data;
        while (true) {
            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Exit");

            System.out.print("\nEnter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    data = sc.nextInt();
                    list.insertFirst(data);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    data = sc.nextInt();
                    list.insertLast(data);
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    data = sc.nextInt();
                    list.delete(data);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    data = sc.nextInt();
                    list.search(data);
                    break;

                case 5:
                    list.display();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
