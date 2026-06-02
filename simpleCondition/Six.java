package Logic.simpleCondition;
import java.util.*;
public class Six {
    public static int check(int a, int b){
        if(a>b){
            return a;
        }else{
            return b;
        }
    }

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a= sc.nextInt();
        System.out.print("Enter second number: ");
        int b= sc.nextInt();

        int large=check(a, b);

        System.out.println("Larger numbeer is: "+large);
        sc.close();
    }
}
