
import java.util.Scanner;
class PasswordChecker {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String password = "java123";
        String input;
        System.out.print("Enter password: ");
        input = sc.nextLine();
        if(input.equals(password)) {
            System.out.println("Login Successful");
        }
        else {
            System.out.println("Incorrect Password");
        }
        sc.close();
    }
}
