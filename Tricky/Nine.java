package Logic.Tricky;
import java.util.*;

public class Nine {
    public static void check(int day1, int day2, int month1, int month2){
        if(month1>month2){
            System.out.println("Date 2 comes first.");
        }else if(month2>month1){
            System.out.println("Date 1 comes first.");
        }else{
            if(day1>day2){
                System.out.println("Date 2 comes first.");
            }else if(day2>day1){
                System.out.println("Date 1 comes first.");
            }else{
                System.out.println("Both dates are same.");
            }
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter day 1: ");
        int day1= sc.nextInt();
        System.out.print("Enter month 1: ");
        int month1= sc.nextInt();
        System.out.print("Enter day 2: ");
        int day2= sc.nextInt();
        System.out.print("Enter month 2: ");
        int month2= sc.nextInt();

        //calling method to check
        check(day1, day2, month1, month2);

        sc.close();
    }
}
