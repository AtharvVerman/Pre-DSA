package Logic.mathLogic;
import java.util.*;

public class One {
    public static void square(int n){
        for(int i=1; i<=n; i++){
            System.out.println(i*i);
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();

        square(n);
        sc.close();
    }
}
