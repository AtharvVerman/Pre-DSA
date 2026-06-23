package Logic.Tricky;

import java.util.*;
public class One{
    public static void check(int x, int y){
        if((x>0 || x<0) && y==0){
            System.out.println("Point lies in x-axis.");
        }else if(x==0 && (y>0 || y<0)){
            System.out.println("Point lies in y-axis.");
        }else if(x==0 && y==0){
            System.out.println("The point lies in center.");
        }else{
            System.out.println("The point lies in one of the quadrant.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value for x-axis: ");
        int x= sc.nextInt();
        System.out.print("Enter the value of y-axis: ");
        int y= sc.nextInt();

        check(x,y);
        sc.close();
    }
}