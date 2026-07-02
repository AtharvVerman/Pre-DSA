package Logic.logicLoop;
import java.util.*;

public class Nine {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= sc.nextInt();
        int oddSum=0;
        int evenSum=0;
        while(num!=0){
            int temp= num%10;
            if(temp%2==0){
                evenSum+=temp;
            }else{
                oddSum+=temp;
            }
            num/=10;
        }
        System.out.println("Sum of even digit of given number is "+evenSum);
        System.out.println("Sum of odd digit of given number is "+oddSum);
        sc.close();

    }    
}
