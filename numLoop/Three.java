package Logic.numLoop;
import java.util.*;

public class Three {
    public static int revNum(int num){
        int rev=0;
        while(num!=0){
           int rem=num%10;
           num/=10;
           rev=(rev*10)+rem; 
        }
        return rev;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num= sc.nextInt();

        //method call
        int reverse = revNum(num);
        if(num==reverse){
            System.out.println("Given number is a pelindrome.");
        }else{
            System.out.println("Given number is not a pelindrome.");
        }
        sc.close();
    }
}
