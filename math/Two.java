package Logic.math;
import java.util.*;

public class Two {
    public static void check(int n){
        int a=n/100;
        int b= (n/10)%10;
        int c= n%10;

        if(b>a && b>c){
            System.out.println(b+" is greatest digit in the number.");
        }else if(a>b && a>c){
            System.out.println(a+" is the greatest digit in the number.");
        }else if(c>a && c>b){
            System.out.println(c+" is the greatest digit in the number.");
        }else{
            System.out.println("All digits are equal.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a three digit number: ");
        int a= sc.nextInt();
        check(a);
        sc.close();
    }
}
