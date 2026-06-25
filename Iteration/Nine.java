package Logic.Iteration;
import java.util.*;

public class Nine {
    public static void Factorial(int n){
        int fact=1;
        for(int i=1; i<=n; i++){
            fact*=i;
        }
        System.out.println("Factorial of the given number is: "+fact);
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        //calling method to find the sum
        Factorial(n);
        sc.close();
    }
}
