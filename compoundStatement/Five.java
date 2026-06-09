package Logic.compoundStatement;
import java.util.*;

public class Five {
    public static void check(int age, int income){
        if(age>=18 && income>=500000){
            System.out.println("Eligible to pay tax.");
        }else{
            System.out.println("Not eligible to pay tax.");
        }
    } 
    
    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the age: ");
        int age= sc.nextInt();
        System.out.print("Enter income in digits: ");
        int income= sc.nextInt();

        //calling method to check if eligible to pay tax.
        check(age, income);
        sc.close();
    }
}
