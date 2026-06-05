package Logic.math;
import java.util.*;

public class Three{
    public static void check(int n){
        int a= n/1000;
        int b= (n/100)%10;
        int c= (n/10)%10;
        int d= n%10;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        if(a==d){
            System.out.println(a+" and "+d+" are equal.");
        }else{
            System.out.println(a+" and "+d+" are not equal.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a four digit number: ");
        int num= sc.nextInt();
        check(num);
        sc.close();
    }
}