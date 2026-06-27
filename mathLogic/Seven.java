package Logic.mathLogic;
import java.util.*;

public class Seven {
    public static void findFactor(int a){
        int factSum=0;
        System.out.print("Factor of "+a+": ");
        for(int i= 1; i<=a; i++){
            if(a%i==0){
                System.out.print(i+ ", ");
                factSum+=i;
            }
        }
        System.out.println("\nSum of the factors of the given number is: "+factSum);
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter the number to find factor: ");
        int a= sc.nextInt();

        findFactor(a);

        sc.close();
    }
}
