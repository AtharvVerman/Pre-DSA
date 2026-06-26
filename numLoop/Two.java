package Logic.numLoop;
import java.util.*;

public class Two {
    public static void revNum(int num){
        int rev=0;
        while(num!=0){
           int rem=num%10;
           num/=10;
           rev=(rev*10)+rem; 
        }
        System.out.println("Reverse of the given number is "+rev);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num= sc.nextInt();

        //method call
        revNum(num);
        sc.close();
    }
}
