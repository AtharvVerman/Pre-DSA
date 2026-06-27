package Logic.mathLogic;
import java.util.*;

public class Four {
    public static void findGCD(int num1, int num2){
        int min= Math.min(num1, num2);
        int gcd=1;
        for(int i= 1; i<=min; i++){
            if(num1%i==0 && num2%i==0){
                gcd=i;
            }
        }
        System.out.println("GCD: "+gcd);
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1= sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2= sc.nextInt();

        //calling method
        findGCD(num1, num2);
        sc.close();
    }
}
