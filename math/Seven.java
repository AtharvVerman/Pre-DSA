package Logic.math;
import java.util.*;

public class Seven{
    public static void check(int a){
        int t= a%2000;
        int tt=a/2000;
        int fh= t%500;
        int tfh= t/500;
        int h= fh/100;
        if(t==fh && fh==h){
            System.out.println("The amount can evenly be distributed into 2000, 500 and 100.");
        }else{
            System.out.println("The amount can be divided into "+tt+" 2000's, "+tfh+" 500's, "+h+" 100's.");
        }
    }
    
    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the amount: ");
        int a= sc.nextInt();
        check(a);
        sc.close();
    }
}