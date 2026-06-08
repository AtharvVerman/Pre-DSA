package Logic.math;
import java.util.*;

public class Ten {
    public static boolean check(int num){
        boolean isPerfectSquare= false;
        for(int i=0; i*i<=num; i++){
            if(i*i==num){
                isPerfectSquare=true;
                break;
            }
        }
        return isPerfectSquare;
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= sc.nextInt();
        boolean p= check(num);
        if(p){
            System.out.println("The given number is a perfect square.");
        }else{
            System.out.println("The given number is not a perfect square.");
        }
        sc.close();
    }
}