package Logic.Pattern;

import java.util.Scanner;

public class Seven {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n= sc.nextInt();

        for(int i= 1; i<n; i++){
            for(int j=0; j<2*i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}
