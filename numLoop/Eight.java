package Logic.numLoop;
import java.util.*;

public class Eight {
    public static void checkPrime(int num){
        boolean isPrime=true;
        if(num<=1){
            System.out.println("The number is not a prime number.");
            return;
        }
        
        for(int i= 2; i<num ; i++){
            if(num%i==0){
                isPrime= false;
                break;
            }
        }
        if(isPrime){
            System.out.println("It is a prime number.");
        }else{
            System.out.println("Number is not a prime number.");
        }
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number to check if it prime: ");
        int num= sc.nextInt();

        //method call
        checkPrime(num);
        sc.close();
    }
}
