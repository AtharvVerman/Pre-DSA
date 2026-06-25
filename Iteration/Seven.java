package Logic.Iteration;
import java.util.*;

public class Seven {
    public static void evenSum(int n){
        int sum=0;
        for(int i=1; i<=n; i++){
            if(i%2==0){
                sum+=i;
            }
        }
        System.out.println("Sum of even numbers from 1 to "+n+" is: "+sum);
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        //calling method to find the sum
        evenSum(n);
        sc.close();
    }
}
