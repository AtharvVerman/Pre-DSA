package Logic.math;
import java.util.*;

public class Nine {
    public static float check(float a, float b){
        return (180-(a+b));
    }
    

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the first angle: ");
        float a= sc.nextFloat();
        System.out.print("Enter the second angle: ");
        float b= sc.nextFloat();
        float c= check(a, b);
        System.out.println("The third angle is "+c);
        sc.close();
    }
}
