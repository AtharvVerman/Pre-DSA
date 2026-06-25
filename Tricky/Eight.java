package Logic.Tricky;
import java.util.*;

public class Eight {
    public static void check(int num){
        int rem;
        int prod=1;
        int sum=0;
        while(num!=0){
            rem=num%10;
            prod*=rem;
            sum+=rem;
            num/=10;
        }
        System.out.println("Product: "+prod+", Sum: "+sum);
        if(prod>sum){
            System.out.println("Product is greater than sum.");
        }else if(sum>prod){
            System.out.println("Sum is greater than product.");
        }else{
            System.out.println("Sum is equal to the product.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number (1-999): ");
        int num= sc.nextInt();

        //calling method
        check(num);
        sc.close();
    }
}
