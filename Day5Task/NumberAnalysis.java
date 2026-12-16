import java.util.Scanner;
public class NumberAnalysis {
    public static long findFactorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * findFactorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        int originalNum = num;
        int temp = num;
        int sumOfDigits = 0;
        int reverseNum = 0;
        int digitCount = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sumOfDigits += digit;
            reverseNum = (reverseNum * 10) + digit;
            digitCount++;
            temp /= 10;
        }
        String isPalindrome = (originalNum == reverseNum) ? "Yes" : "No";
        temp = originalNum;
        int armstrongSum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;
            for (int i = 1; i <= digitCount; i++) {
                power *= digit;
            }
            armstrongSum += power;
            temp /= 10;
        }
        String isArmstrong = (originalNum == armstrongSum) ? "Yes" : "No";
        boolean primeFlag = true;
        if (originalNum <= 1) {
            primeFlag = false;
        } else {
            for (int i = 2; i <= originalNum / 2; i++) {
                if (originalNum % i == 0) {
                    primeFlag = false;
                    break;
                }
            }
        }
        String isPrime = primeFlag ? "Yes" : "No";
        long factorialResult = findFactorial(sumOfDigits);
        System.out.println("\n===== NUMBER ANALYSIS =====\n");
        System.out.println("Original Number: " + originalNum);
        System.out.println("Sum of Digits: " + sumOfDigits);
        System.out.println("Reverse Number: " + reverseNum);
        System.out.println("Digit Count: " + digitCount);
        System.out.println("Palindrome: " + isPalindrome);
        System.out.println("Armstrong: " + isArmstrong);
        System.out.println("Prime: " + isPrime);
        System.out.println("Factorial of Digit Sum: " + factorialResult);
        sc.close();
    }
}
