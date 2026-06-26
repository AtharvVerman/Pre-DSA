package Logic.numLoop;
import java.util.*;

public class Six {
    public static void check(int num){
        int sum=0;
        for(int i=1; i<=num/2; i++){
            if(num%i==0){
                sum+=i;
            }
        }
        if(num==sum){
            System.out.println("The given number is a perfect number.");
        }else{
            System.out.println("The given number is not a perfect number.");
        }
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number to check if it is a perfect number: ");
        int num= sc.nextInt();

        //method call
        check(num);
        sc.close();
    }
}
