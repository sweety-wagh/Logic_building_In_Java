import java.util.*;
class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);
        switch (operator) {
            case '+':
                System.out.print(a + b);
                break;
            case '-':
                System.out.print(a - b);
                break;
            case '*':
                System.out.print(a * b);
                break;
            case '/':
                if (b == 0) {
                    System.out.print("Cannot divide by zero");
                } else {
                    System.out.print(a / b);
                }
                break;
            default:
                System.out.print("invalid operator");
        }
    }
}
