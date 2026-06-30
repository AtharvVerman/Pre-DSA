package Logic.Pattern;
import java.util.*;

public class One5 {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int row= sc.nextInt();
        for(int i=1; i<=row; i++){
            for(int j=1; j<=i; j++){
                int val=(i+j+1)%2;
                System.out.print(val+"");
            }
            System.out.println();
        }
        sc.close();
    }
}
