package Logic.compoundStatement;
import java.util.*;

public class Six {
    public static void check(int a, int b){
        if(a>=0 && b>=0){
            System.out.println("Both the numbers are positive.");
            if(a+b<100){
                System.out.println("Sum of the given two numbers is less than 100.");
            }else{
                System.out.println("The sum of the given numbers is not less than 100.");
            }
        }else{
            System.out.println("Both numbers are not positive.");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a= sc.nextInt();
        System.out.print("Enter the second number: ");
        int b= sc.nextInt();

        //calling method.
        check(a, b);
        sc.close();
    }
}
