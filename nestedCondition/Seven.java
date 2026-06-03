package Logic.nestedCondition;
import java.util.*;
public class Seven {
    public static void check(int a, int b){
        if(a%2==0 || b%2==0){
            if(a%2==0 && b%2==0){
                System.out.println("Both are even number.");
            }else if(a%2==0){
                System.out.println(a+" is even and "+b+" is odd number.");
            }else{
                System.out.println(b+" is even and "+a+" is odd number.");
            }
        }else{
            System.out.println("Both are odd number.");
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a= sc.nextInt();
        System.out.print("Enter second number: ");
        int b= sc.nextInt();

        //function call
        check(a,b);
        sc.close();
    }
}
