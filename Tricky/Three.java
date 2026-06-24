package Logic.Tricky;
import java.util.*;

public class Three {
    public static void check(int day, int month){
        if((month==1 || month == 3 || month == 5 || month == 7 || month == 8 || month ==10 || month == 12) && (day>=1 && day<=31)){
            System.out.println("Valid date.");
        }else if((month == 4 || month == 6 || month == 9 || month == 11) && (day>=1 && day <=30)){
            System.out.println("Valid date.");
        }else if(month==2 && (day>=1 && day<=28)){
            System.out.println("Valid date.");
        }else{
            System.out.println("Not a valid date.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the month: ");
        int month= sc.nextInt();
        System.out.print("Enter the day: ");
        int day= sc.nextInt();

        //calling method to check if the provided day and month is valid or not
        check(day, month);
        sc.close();
    }
}
