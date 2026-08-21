import java.util.*;

 class average {
    public static void main (String args[]) {
        Scanner Sc = new Scanner(System.in);
        
        // Adding prompts makes it clear when the program is waiting for you
        System.out.print("Enter first number: ");
        int a = Sc.nextInt();
        
        System.out.print("Enter second number: ");
        int b = Sc.nextInt();
        
        System.out.print("Enter third number: ");
        int c = Sc.nextInt();
        
        double average = (a + b + c) / 3.0;
        
        System.out.println("The average of " + a + ", " + b + ", and " + c + " is: " + average);
        
        Sc.close();
    }
}
