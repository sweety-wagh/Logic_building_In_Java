import java.util.Scanner;

public class CountNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[6];
        
        System.out.print("Enter 6 integers: ");
        int positiveCount = 0;
        int negativeCount = 0;
        
        for (int i = 0; i < 6; i++) {
            numbers[i] = scanner.nextInt();
            if (numbers[i] > 0) {
                positiveCount++;
            } else if (numbers[i] < 0) {
                negativeCount++;
            }
        }
        
        System.out.println("Positive numbers: " + positiveCount);
        System.out.println("Negative numbers: " + negativeCount);
        
        scanner.close();
    }
}

