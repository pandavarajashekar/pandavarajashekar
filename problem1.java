import java.util.Scanner;

class Calculator {
    double a, b;
    Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }
    double add() {
        return a + b;
    }

    double subtract() {
        return a - b;
    }

    double multiply() {
        return a * b;
    }

    double divide() {
        if (b != 0) {
            return a / b;
        } else {
            System.out.println("Error: Division by zero!");
            return 0;
        }
    }
}

public class CalculatorDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        sc.nextLine(); 
        System.out.print("Enter operation (add, subtract, multiply, divide): ");
        String op = sc.nextLine();

        Calculator calc = new Calculator(a, b);
        double result = 0;

        if (op.equalsIgnoreCase("add")) {
            result = calc.add();
        } else if (op.equalsIgnoreCase("subtract")) {
            result = calc.subtract();
        } else if (op.equalsIgnoreCase("multiply")) {
            result = calc.multiply();
        } else if (op.equalsIgnoreCase("divide")) {
            result = calc.divide();
        } else {
            System.out.println("Invalid operation!");
        }

        System.out.println("Result: " + result);
        sc.close();
    }
}
