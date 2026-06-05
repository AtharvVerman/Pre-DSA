package Logic.math;
import java.util.*;
public class One {
    public static void check(int n){
        int a= n/100;
        int b= (n/10)%10;
        int c= n%10;


        System.out.println("a= "+a);
        System.out.println("b= "+b);
        System.out.println("c= "+c);
        //check if digits are equal
        if(a==b && b==c){
            System.out.println("All the digits are equal.");
        }else if(a==b || b==c || a==c){
            System.out.println("Two digits are equal.");
        }else{
            System.out.println("None of the digits are equal.");
        }
    }

    //main method.
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a three digit number: ");
        int a= sc.nextInt();
        check(a);
        sc.close();
    }
}
