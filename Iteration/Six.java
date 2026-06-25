package Logic.Iteration;
import java.util.*;

public class Six {
    public static void sum(int n){
        int sumN=0;
        for(int i=0; i<=n; i++){
            sumN+=i;
        }
        System.out.println("Sum of first "+n+" natural numbers is: "+sumN);
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();
        //method call
        sum(n);
        sc.close();
    }
}
