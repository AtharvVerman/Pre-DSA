package Logic.Pattern;
import java.util.*;

public class Two5 {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the highest value: ");
        int high= sc.nextInt();

        for(int i=0; i<=high-1; i++){
            for(int j=i; j<high; j++){
                System.out.print(" ");
            }
            for(int j= high; j>=high-i ; j--){
                System.out.print(j);
            }
            for(int j= high-i+1; j<=high ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
        sc.close();
    }
}
