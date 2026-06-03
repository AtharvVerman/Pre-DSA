package Logic.nestedCondition;
import java.util.*;
public class Nine {
    public static String printDay(int a){
        String days[]={"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        return days[a-1];
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the day from (1-7): ");
        int a=sc.nextInt();
        String day= printDay(a);
        System.out.println(day);
        sc.close();
    }
}
