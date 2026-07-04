package Logic.fRecursion;
import java.util.*;

public class xPowN {
    public static int xpown(int x, int n){
        if(x==0){
            return 0;
        }
        if(n==0){
            return 1;
        }
        int xpownm1= xpown(x, n-1);
        int xpown= x*xpownm1;
        return xpown;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of x: ");
        int x= sc.nextInt();
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        int pow= xpown(x, n);
        System.out.println(x+" to the power "+n+" is "+pow);
        sc.close();
    }
}
