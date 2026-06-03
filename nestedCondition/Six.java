package Logic.nestedCondition;
import java.util.*;
public class Six {
    public static void vote(int age){
        if(age>=18){
            System.out.println("Eligible to vote...👍🏽");
        }else{
            System.out.println("Not eligible to vote...👎🏽");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your age: ");
        int a= sc.nextInt();
        vote(a);
        sc.close();
    }
}
