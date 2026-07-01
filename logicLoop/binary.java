package Logic.logicLoop;
import java.util.*;

public class binary {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= sc.nextInt();
        int temp;
        int b=0;
        int place=1;
        int num1= num;
        while(num!=0){
            temp= num%2;
            b= b+temp*place;
            place*=10;
            num/=2;
            // System.out.println(b);
        }
        System.out.println(num1+" "+b);
        sc.close();
    }
}
