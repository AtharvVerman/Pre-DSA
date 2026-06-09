package Logic.compoundStatement;
import java.util.*;

public class Four {
    //method to see if it is am or pm.
    public static void check(int hr, int min){
        if((hr>=0 && hr<12) &&(min>=0 && min<=59)){
            System.out.println("AM");
        }else if((hr>=12 && hr<24) && (min>=0 && min<=59)){
            System.out.println("PM");
        }else{
            System.out.println("Check the time again.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the hour: ");
        int hr= sc.nextInt();
        System.out.print("Enter the minute: ");
        int min= sc.nextInt();

        //calling the method to check if it is AM or PM.
        check(hr, min);
        sc.close();
    }
}
