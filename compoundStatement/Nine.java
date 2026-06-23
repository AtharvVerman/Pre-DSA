package Logic.compoundStatement;
import java.util.*;
public class Nine{
    public static void charge(int unit, int rate){
        System.out.println("Bill in rupees: "+unit*rate);
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the unit used: ");
        int unit= sc.nextInt();
        System.out.print("Enter the rate in rupees: ");
        int rate= sc.nextInt();
        
        charge(unit, rate);
        sc.close();
    }
}