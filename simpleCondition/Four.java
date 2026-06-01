package Logic.simpleCondition;
import java.util.*;

public class Four {
    public static void check(int a){
        if(a%3==0 && a%5==0){
            System.out.println("The given number is divisible by 3 and 5 both.");
        }else if(a%3==0 && a%5!=0){
            System.out.println("The number is divisible by 3 only");
        }else if(a%5==0 && a%3!=0){
            System.out.println("The number is divisible by 5 only.");
        }else{
            System.out.println("The number is neither divisible by 5 nor 3.");
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a=sc.nextInt();
        check(a);
        sc.close();
    }
}
