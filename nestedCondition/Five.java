package Logic.nestedCondition;
import java.util.*;
public class Five {
    public static void greeting(int a){
        if(a>=0 && a<=12){
            System.out.println("Good Morning😇");
        }else if(a>12 && a<=16){
            System.out.println("Good Afternoon☀️");
        }else if(a>16 && a<=19){
            System.out.println("Good Evening🌆");
        }else if(a>19 && a<=23){
            System.out.println("Good Night🌚");
        }else{
            System.out.println("Invalid time...😊");
        }
    }

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the time from(0-23): ");
        int time= sc.nextInt();

        greeting(time);
        sc.close();
    }
}
