package Logic.logicLoop;
import java.util.*;

public class Five {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= sc.nextInt();
        int temp;
        int larg= Integer.MIN_VALUE;
        int small= Integer.MAX_VALUE;
        while(num!=0){
            temp=num%10;
            if(temp>larg){
                larg=temp;
            }
            if(temp<small){
                small=temp;
            }
            num/=10;
        }
        System.out.println("Largest digit: "+larg+", Smallest digit: "+small);
        sc.close();
    }
}
