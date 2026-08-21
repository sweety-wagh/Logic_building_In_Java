import java.util.Scanner;

 class evenoddsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int evenSum = 0;
        int oddSum = 0;
        int n;
        
        System.out.print("Enter a number: ");
        n = sc.nextInt();
         {
            if (n % 2 == 0) {
                evenSum += n; // Add to even sum
            } else {
                oddSum += n; // Add to odd sum
            }
        }

        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
    }
}
