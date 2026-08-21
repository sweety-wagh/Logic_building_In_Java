import java.util.*;
 class Tax {
    public  static void main (string args[]){
        Scanner sc = new Scanner (System.in);
        int income =sc.nextInt();
        if (income<=250000){
            System.out.print("No tax");
        }
        else if (income>250000 && income<=500000){
            System.out.print("5% tax");
        }
        else if (income>500000 && income<=1000000){
            System.out.print("20% tax");
        }
        else{
            System.out.print("30% tax");
        }
    }
}
