package Logic.simpleCondition;
import java.util.*;
public class Seven {
    public static int check(int a, int b, int c){
        if(a>b && a>c){
            return a;
        }else if(b>a && b>c){
            return b;
        }else{
            return c;
        }
    }

    //main 
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a=sc.nextInt();
        System.out.print("Enter the second number: ");
        int b=sc.nextInt();
        System.out.print("Enter the third number: ");
        int c=sc.nextInt();

        //calling function to check the largest number and storing the number in the variable called large.
        int large= check(a,b,c);

        System.out.println("The largest number in the given numbers is: "+large);
        sc.close();
    }
}
