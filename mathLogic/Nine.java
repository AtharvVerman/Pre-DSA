package Logic.mathLogic;
import java.util.*;

public class Nine {
    public static void printAP(int a, int d, int n){
        for(int i=1; i<=n; i++){
            int t= a+(i-1)*d;
            System.out.print(t+" ");
        }
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of 'a': ");
        int a= sc.nextInt();

        System.out.print("Enter the value of 'd': ");
        int d= sc.nextInt();
        
        System.out.print("Number of terms: ");
        int n= sc.nextInt();

        //method call
        printAP(a, d, n);

        sc.close();
    }
}
