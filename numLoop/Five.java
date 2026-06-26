package Logic.numLoop;
import java.util.*;

public class Five{
    public static void armstrong(int num){
        int count=0;
        int original= num;
        int temp= num;
        int sum=0;

        //count the number of digits in the number
        while(temp!=0){
            count++;
            temp /= 10;
        }

        temp=num;

        //calculate the sum with the power
        while(temp!=0){
            int digit= temp%10;
            sum += (int) Math.pow(digit, count);
            temp/=10;
        }

        //check if armstrong
        if(sum==original){
            System.out.println("The given number is an armstrong number.");
        }else{
            System.out.println("The given number is not an armstrong number.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number to check if armstrong: ");
        int num= sc.nextInt();

        //function call
        armstrong(num);
        sc.close();
    }
}