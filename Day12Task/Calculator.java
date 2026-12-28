package Day12Task;

class Calculator {   
    public int add(int a, int b) {
        return a + b;
    }
    public double add(double a, double b) {
        return a + b;
    }
    
    public int subtract(int a, int b) {
        return a - b;
    }
    public double subtract(double a, double b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }
    public double multiply(double a, double b) {
        return a * b;
    }
   
    public int divide(int a, int b) {
        if (b != 0) {
            return a / b;
        }
        throw new ArithmeticException("Cannot divide by zero");
    }
    public double divide(double a, double b) {
        if (b != 0) {
            return a / b;
        }
        throw new ArithmeticException("Cannot divide by zero");
    }
  
    public int modulus(int a, int b) {
        return a % b;
    }
    public double modulus(double a, double b) {
        return a % b;
    }
   
    public double power(int a, int b) {
        return Math.pow(a, b);
    }
    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Add: " + c.add(10, 5));
        System.out.println("Add: " + c.add(10.5, 5.5));

        System.out.println("Subtract: " + c.subtract(10, 5));
        System.out.println("Subtract: " + c.subtract(10.5, 5.5));

        System.out.println("Multiply: " + c.multiply(10, 5));
        System.out.println("Multiply: " + c.multiply(10.5, 5.5));

        System.out.println("Divide: " + c.divide(10, 5));
        System.out.println("Divide: " + c.divide(10.5, 5.5));

        System.out.println("Modulus: " + c.modulus(10, 3));
        System.out.println("Modulus: " + c.modulus(10.5, 3.5));

        System.out.println("Power: " + c.power(2, 3));
        System.out.println("Power: " + c.power(2.5, 2));
    }
}