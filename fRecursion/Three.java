package Logic.fRecursion;
import java.util.*;

public class Three {
    public static void printEven(int i, int n){
        if(i==n){
            if(i%2==0){
                System.out.print(i);
                return;
            }else{
                return;
            }
        }
        if(i%2==0){
            System.out.print(i+", ");
        }
        printEven(i+1, n);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        printEven(1, n);
        sc.close();
    }
}
