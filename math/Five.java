package Logic.math;
import java.util.*;

public class Five {
    public static void check(int a){
        int l=a%10;
        if(a%7==0 && l==7){
            System.out.println("The number is divisible by 7 and it ends with 7 too.");
        }else if(a%7==0 && l!=7){
            System.out.println("The number is divisible by 7.");
        }else if(a%7!=0 && l==7){
            System.out.println("The  number ends with 7.");
        }else{
            System.out.println("The nubmer is neither divisible by 7 nor it ends with 7.");
        }
    }

    //main
    public static void main(String arg[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number to check: ");
        int a= sc.nextInt();
        check(a);
        sc.close();
    }
}
