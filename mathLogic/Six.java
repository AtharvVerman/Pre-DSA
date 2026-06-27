package Logic.mathLogic;
import java.util.*;

public class Six {
    public static void findFactor(int a){
        System.out.print("Factor of "+a+": ");
        for(int i= 1; i<=a; i++){
            if(a%i==0){
                System.out.print(i+ ", ");
            }
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter the number to find factor: ");
        int a= sc.nextInt();

        findFactor(a);

        sc.close();
    }
}
