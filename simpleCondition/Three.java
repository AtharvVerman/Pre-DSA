package Logic.simpleCondition;
import java.util.*;

public class Three{
    public static void check(int a){
        if(a%5==0){
            System.out.println("The number is divisible by 5.");
        }else{
            System.out.println("The number is not divisible by 5.");
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the number: ");
        int a=sc.nextInt();

        check(a);

        sc.close();
    }
}
