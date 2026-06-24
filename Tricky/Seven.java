package Logic.Tricky;
import java.util.*;

public class Seven {
    public static void check(int num){
        int first= num/100;
        int mid= (num/10)%10;
        int last= num%10;

        System.out.println("first: "+first);
        System.out.println("mid: "+mid);
        System.out.println("last: "+last);
        if(last+first==mid){
            System.out.println("The sum of first and last digit is equal to mid term.");
        }else{
            System.out.println("Sum of first and last digit is not equal to mid term.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a three digit number: ");
        int num= sc.nextInt();

        //calling method to check if the sum of first and last digit of given number is equal to mid term
        check(num);

        sc.close();
    }
}
