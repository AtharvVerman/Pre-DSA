package Logic.math;
import java.util.*;

public class Six {
    //function to check if the quadrant
    public static void check(int x, int y){
        if(x>0 && y>0){
            System.out.println("First quadrant.");
        }else if(x<0 && y>0){
            System.out.println("Second quadrant.");
        }else if(x<0 && y<0){
            System.out.println("Third quadrant.");
        }else if(x>0 && y<0){
            System.out.println("Fourth quadrant.");
        }else{
            System.out.println("The point lie at the center.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of x: ");
        int x= sc.nextInt();
        System.out.print("Enter the value of y: ");
        int y= sc.nextInt();
        check(x, y);
        sc.close();
    }
}
