package Logic.mathLogic;
import java.util.*;

public class Three {
    public static void numDivisible(int a, int b){
        for(int i=a; i<=b; i++){
            if(i%7==0){
                System.out.println(i);
            }
        }
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of a: ");
        int a= sc.nextInt();
        System.out.print("Enter the value of b: ");
        int b= sc.nextInt();

        numDivisible(a, b);
        sc.close();
    }
}
