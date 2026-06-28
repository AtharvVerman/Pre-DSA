package Logic.Pattern;
import java.util.*;

public class Three {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of stars: ");
        int n= sc.nextInt();

        for(int i= 1; i<=n; i++){
            System.out.print("*  ");
        }
        sc.close();
    }
    
}
