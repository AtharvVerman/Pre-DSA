package Logic.compoundStatement;
import java.util.*;

public class Two {
    public static void check(int a){
        if(a%5==0 && a%3==0){
            System.out.println("FizzBuzz");
        }else if(a%5==0){
            System.out.println("Buzz");
        }else if(a%3==0){
            System.out.println("Fizz");
        }else{
            System.out.println("The number is not divisible by either 3 or 5.");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= sc.nextInt();
        check(num);
        sc.close();
    }
}
