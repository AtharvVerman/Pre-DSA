package Logic.math;
import java.util.*;

public class Eight{
    public static void check(int a){
        if(a>100 && a<999){
            System.out.println("The number entered is between 100 and 999.");
        }else{
            System.out.println("The number doesn't lie between 100 and 999.");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check: ");
        int a= sc.nextInt();
        check(a);
        sc.close();
    }
}