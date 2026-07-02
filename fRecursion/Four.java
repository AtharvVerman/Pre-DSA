package Logic.fRecursion;
import java.util.*;

public class Four {
    public static void printOdd(int i, int n){
        if(n==i){
            if(i%2!=0){
                System.out.print(i);
                return;
            }else{
                return;
            }
        }
        if(i%2!=0){
            System.out.print(i+", ");
        }
        printOdd(i+1, n);
    }

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        printOdd(1, n);
        sc.close();
    }
}
