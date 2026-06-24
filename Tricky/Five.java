package Logic.Tricky;
import java.util.*;

public class Five {
    public static void check(int first, int second, int third){
        if(second - first == third - second){
            System.out.println("It is an arithmetic progression.");
        }else{
            System.out.println("It is not an arithmetic progression.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a= sc.nextInt();
        System.out.print("Enter the second number: ");
        int b= sc.nextInt();
        System.out.print("Enter the third number: ");
        int c= sc.nextInt();

        //calling method to check if the given term is an ap
        check(a, b, c);
        sc.close();
    }
}
