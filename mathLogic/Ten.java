package Logic.mathLogic;
import java.util.*;

public class Ten {
    public static void printGP(int a, int r, int n){
        for(int i=1; i<=n; i++){
            int t= (int) (a* Math.pow(r, (i-1)));
            System.out.print(t+" ");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter the value of 'a': ");
        int a= sc.nextInt();

        System.out.print("Enter the value of 'r': ");
        int r= sc.nextInt();

        System.out.print("Enter the number of terms required: ");
        int n= sc.nextInt();

        //method call
        printGP(a, r, n);

        sc.close();
    }
}
