package Logic.nestedCondition;
import java.util.*;
public class Four {
    public static void check(int a, int b){
        if(a%b==0){
            System.out.println(b+" completely divides "+a);
        }else if(b%a==0){
            System.out.println(a+" completely divides "+b);
        }else{
            System.out.println("Non divides either.");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a= sc.nextInt();
        System.out.print("Enter second number: ");
        int b= sc.nextInt();

        //function call
        check(a,b);
        sc.close();
    }
}
