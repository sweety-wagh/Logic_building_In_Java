import java.util.Scanner; // Fixes: "Scanner cannot be resolved to a type"

class Integer { 
    public static void main (String[] args) { 
        Scanner sc = new Scanner(System.in); 
        
        // Changed variable name from "new" to "number" to fix syntax errors
        int number = sc.nextInt(); 
        
        if (number > 0) { 
            System.out.println("Positive"); 
        } else if (number < 0) { 
            System.out.println("Negative"); 
        } else { 
            System.out.println("Zero"); 
        } 
    } 
}
