package Logic.fRecursion;
import java.util.*;

public class Six {
    static int fact=1;
    public static void printFact(int n, int i){
        if(n==i){
            fact*=i;
            System.out.println("Factorial of "+n+" is "+fact);
            return;
        }
        fact*=i;
        printFact(n, ++i);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        printFact(n, 1);
        sc.close();
    }
}
