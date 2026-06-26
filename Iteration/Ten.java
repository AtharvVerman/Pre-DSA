package Logic.Iteration;
import java.util.*;

public class Ten {
    public static int digitProd(int num){
        int prod=1;
        while(num!=0){
            int digit= num%10;
            prod*=digit;
            num/=10;
        }
        return prod;
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number to find product of it's digits: ");
        int num= sc.nextInt();

        //calling and storing the product of the digits of the given number in the veriable named Product
        int product= digitProd(num);
        System.out.println("Product of the digits of the given number: "+product);
        sc.close();
    }
}
