package Logic.Pattern;
import java.util.*;

public class One8 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows= sc.nextInt();

        System.out.print("Enter starting character: ");
        String chs= sc.next();

        
        for(int i=1; i<=rows; i++){
            char ch= chs.charAt(0);
            for(int j=1; j<=i; j++){
                System.out.print(ch+" ");
                ch++;
            }
            System.out.println();
        }
        sc.close();
    }
}
