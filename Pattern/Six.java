package Logic.Pattern;

import java.util.Scanner;

public class Six {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of stars needed in the last row: ");
        int n= sc.nextInt();
        for(int i= 1; i<=n; i++){

            for(int j=0; j<=n-i-1; j++){
                System.out.print(" ");
            }

            for(int k=1; k<=i; k++){
                System.out.print("*");
            }

            System.out.println();

        }
        sc.close();
    }    
}
