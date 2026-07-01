package Logic.Pattern;
import java.util.*;

public class Two3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the mid value: ");
        int mid= sc.nextInt();
        for(int i= 1; i<=mid; i++){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i= mid; i>=1; i--){
            for(int j=i; j>=1; j--){
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
