package Logic.nestedCondition;
import java.util.*;
public class Ten {
    public static int days(int a){
        if(a%2==0){
            if(a==2){
                return 28;
            }else{
                return 30;
            }
        }else{
            return 31;
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the month in number (1-12): ");
        int a= sc.nextInt();
        int day= days(a);
        System.out.println("Number of days in the given month is "+day);
        sc.close();
    }
}
