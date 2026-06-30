package Logic.Pattern;
import java.util.*;

public class One9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows= sc.nextInt();

        char ch= 'A';

        for(int i=1; i<=rows; i++){
            for(int j=i; j<rows; j++){
                System.out.print(" ");
            }

            for(int k=1; k<=(2*i-1); k++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
        sc.close();
    }
    
}
