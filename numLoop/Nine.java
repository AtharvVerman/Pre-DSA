package Logic.numLoop;
import java.util.*;

public class Nine {
    public static void fibonacci(int n){
        int first=0;
        int second= 1;
        System.out.println("Fibonacci series: ");
        for(int i = 0; i <= n; i++){
            System.out.print(first+" ");
            int next= first+ second;
            first= second;
            second = next; 
        }
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int n= sc.nextInt();

        fibonacci(n);

        sc.close();
    }
}
