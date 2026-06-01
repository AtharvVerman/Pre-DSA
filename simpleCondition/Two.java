package Logic.simpleCondition;
import java.util.*;

class Two{
    public static void check(int n){
        if(n%2==0){
            System.out.println("The number is an even number.");
        }else{
            System.out.println("The number is an odd number");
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