package Logic.math;

import java.util.*;

public class Four {
    public static void check(int num) {
        int i = 0;
        if (num == 0) {
            System.out.println("Please check the number. The number entered is zero.");
        } else {
            while (num != 0) {
                num /= 10;
                i++;
            }
            if (i == 1) {
                System.out.println("The number is a digit number.");
            } else if (i == 2) {
                System.out.println("The number is double digit number.");
            } else {
                System.out.println("The number is multi digit number.");
            }
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        check(num);
        sc.close();
    }
}
