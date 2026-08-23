import java.util.Scanner;
import java.util.Arrays;

public class FindLargest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        
        System.out.print("Enter 5 integers: ");
        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();
        }
        
        int max = Arrays.stream(numbers).max().getAsInt();
        
        System.out.println("The largest element is: " + max);
        
        scanner.close();
    }
}

