package Logic.simpleCondition;
import java.util.*;
class One{
    public static void check(int n){
        if(n<0){
            System.out.println("The given number is a negative number.");
        }else if(n>0){
            System.out.println("The given number is positive number.");
        }else{
            System.out.println("The given number is a zero.");
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a= sc.nextInt();
        check(a);
        sc.close();
    }
}