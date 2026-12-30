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

    // Insert at Beginning
    void insertFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        System.out.println("Student Registered Successfully");
    }

    // Insert at End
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
        System.out.println("Student Registered Successfully");
    }

    // Delete Registration
    void delete(int data) {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        if (head.data == data) {
            head = head.next;
            System.out.println("Registration Cancelled Successfully");
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.data != data) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Registration ID Not Found");
        } 
        else {
            temp.next = temp.next.next;
            System.out.println("Registration Cancelled Successfully");
        }
    }

    // Search Registration
    void search(int data) {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }
        Node temp = head;
        while (temp != null) {
            if (temp.data == data) {
                System.out.println("Registration ID " + data + " Found");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Registration ID " + data + " Not Found");
    }

    // Display Registrations
    void display() {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }
        Node temp = head;
        System.out.println("Registered Students:");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}

public class CollegeEvent{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        int choice, data;
        while (true) {
            System.out.println("\n1. Register at Beginning");
            System.out.println("2. Register at End");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Search Registration");
            System.out.println("5. Display Registrations");
            System.out.println("6. Exit");
            System.out.print("\nEnter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Registration ID: ");
                    data = sc.nextInt();
                    list.insertFirst(data);
                    break;

                case 2:
                    System.out.print("Enter Registration ID: ");
                    data = sc.nextInt();
                    list.insertLast(data);
                    break;

                case 3:
                    System.out.print("Enter Registration ID: ");
                    data = sc.nextInt();
                    list.delete(data);
                    break;

                case 4:
                    System.out.print("Enter Registration ID: ");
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