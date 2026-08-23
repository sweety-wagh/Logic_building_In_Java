
import java.util.Scanner;

 class Checkages {

    public static void checkAgeCategory(int age) {
        if (age < 18) {
            System.out.println("You are a minor.");
        } else if (age >= 60) {
            System.out.println("You are a senior citizen.");
        } else {
            System.out.println("You are an adult.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your age: ");
        int userAge = scanner.nextInt();
        
        checkAgeCategory(userAge);
        
        scanner.close();
    }
}

