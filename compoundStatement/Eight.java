package Logic.compoundStatement;
import java.util.*;

public class Eight{
    public static void check(int a){
        if(a>=1&&a<=5){
            System.out.println("Weekday");
        }else if(a==6 || a==7){
            System.out.println("Weekend");
        }else{
            System.out.println("Check the input");
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the day: ");
        int a= sc.nextInt();
        check(a);
        sc.close();
    }
}