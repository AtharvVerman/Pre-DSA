package Logic.simpleCondition;
import java.util.*;
public class Five {
    public static void check(int y){
        if(y%4==0 && y%100!=0){
            System.out.println("The year is a leap year.");
        }else if(y%400==0){
            System.out.println("The year is a leap year.");
        }else{
            System.out.println("The given year is not a leap year.");
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the year to check: ");
        int y=sc.nextInt();
        check(y);
        sc.close();
    }
}
