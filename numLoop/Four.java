package Logic.numLoop;
import java.util.*;

public class Four {
    public static void sumNum(int num){
        int sum=0;
        while(num!=0){
            int rem= num%10;
            sum+=rem;
            num/=10;
        }
        System.out.println("Sum of the digits of the  given is "+sum);
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= sc.nextInt();

        //calling the method to print the sum of the digits of the given number.
        sumNum(num);
        sc.close();
    }
}
