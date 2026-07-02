package Logic.fRecursion;
import java.util.*;

public class One {
    public static void printnum(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.print(n+", ");
        printnum(n-1);
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number to start with: ");
        int n= sc.nextInt();

        //function call
        printnum(n);
        sc.close();
    }
}
