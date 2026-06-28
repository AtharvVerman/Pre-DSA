package Logic.mathLogic;
import java.util.*;

public class Eight {
    //function to print the sum of factorial of each digit of the given number.
    public static int factSum(int num){
        int sum=0;
        while(num!=0){
            int temp=num%10;
            num/=10;
            int fact=1; //because it is needed just after the extraction of the digit.
            for(int i=1; i<=temp; i++){
                fact*=i;
            }
            sum+=fact;
        }
        return sum;
    }
    
    //method to find if the given number is a strong number(Number that is equal to the sum of the factorial of each digit).
    
    public static void strongNum(int sum, int num){
        if(sum == num) {
            System.out.println("The given number is a strong number.");
        }else{
            System.out.println("The given number is not a strong number.");
        }
    }
    
    //main method.
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= sc.nextInt();
        
        //method call to find the sum of the factorial of digits of the number.
        int sum= factSum(num);
        
        System.out.println("Sum of factorial of each digit of the given number is: "+sum);
        //method call to find if the given number is a strong number.
        strongNum(sum, num);

        sc.close();

    }
}
