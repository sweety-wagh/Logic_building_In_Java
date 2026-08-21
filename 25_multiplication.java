 class multiplication {
    public static void main(String[] args ) {
        
        int num = 5; // Number to multiply
        int limit = 10; // Limit for multiplication table

        System.out.println("Multiplication Table of " + num + ":");
        for (int i = 1; i <= 10; i++) {
            int result = num * i;
            System.out.println(num + " x " + i + " = " + result);
        }
    }
}
