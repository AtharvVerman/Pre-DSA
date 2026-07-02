package Logic.logicLoop;
import java.util.*;

public class Eight {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        for(int i= 1; i<= n; i++){
            int fact=1;
            for(int j=i; j>=1; j--){
                fact*=j;
            }
            System.out.println("Factorial of "+i+" is "+fact);
        }
        sc.close();
    }
}
