import java.util.*;

 class total {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        float pencil=sc.nextFloat();
        float eraser=sc.nextFloat();
        float sharpener=sc.nextFloat();
        float total=pencil+eraser+sharpener;
        System.out.println(total);
        float newtotal=total+(0.18f*total);
        System.out.println(newtotal);
        sc.close();

}    
}
