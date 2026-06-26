package Logic.numLoop;
import java.util.*;

public class One {
    public static void countDigit(int num){
        int count=0;
        while(num!=0){
            num=num/10;
            count++;
        }
        System.out.println("Number of digit in the given number is: "+count);
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();

        countDigit(num);

        sc.close();
    }
}
