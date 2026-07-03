package Logic.fRecursion;
import java.util.*;

public class Five{
    static int sum=0;
    public static void printSum(int n, int i){
        if(n==i){
            sum+=i;
            System.out.println("Sum of first "+n+" natural numbers: "+sum);
            return;
        }
        sum+=i;
        printSum(n, i+1);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        printSum(n, 1);
        sc.close();
    }
}