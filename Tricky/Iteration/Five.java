package Logic.Tricky.Iteration;
import java.util.*;

public class Five {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number to print table of: ");
        int num= sc.nextInt();
        System.out.println("Table of "+num);
        for(int i= 1; i<=10; i++){
            System.out.println(num*i);
        }
        sc.close();
    }
}
