package Logic.nestedCondition;
import java.util.*;
public class One {
    public static void check(int a, int b, int c){
        if(b+c>a ||b+a>c||a+c>b){
            System.out.println("The given triangle is valid triangle.");
            if(a==b && b==c){
                System.out.println("It is an Equilateral Triangle.");
            }else if(a==b || b==c || a==c){
                System.out.println("It is an Isosceles Triangle.");
            }else{
                System.out.println("It is a Scalene Triangle.");
            }
        }else{
            System.out.println("It is not a valid triangle.");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter first side of the traingle: ");
        int a= sc.nextInt();
        System.out.print("Enter second side of the traingle: ");
        int b= sc.nextInt();
        System.out.print("Enter third side of the traingle: ");
        int c= sc.nextInt();

        check(a, b,c);

        sc.close();
    }
}
