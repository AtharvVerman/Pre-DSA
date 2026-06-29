package Logic.Pattern;
import java.util.*;

public class Ten {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n= sc.nextInt();

        for(int i=0; i<=n; i++){

            //print space;
            for(int j=0; j<n-i; j++){
                System.out.print("b");
            }

            //print star;
            for(int k=0; k<2*i+1; k++){
                if(k%2==0){
                    System.out.print("*");
            
                }else{
                    System.out.print("b");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
