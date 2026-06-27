package Logic.mathLogic;
import java.util.*;

public class Five {
    public static void findLCM(int a, int b){
        int max= Math.max(a, b);
        while(true){
            if(max%a==0 && max%b==0){
                System.out.println("LCM: "+max);
                break;
            }
            max++;
        }
    }

    //main method
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a= sc.nextInt();
        System.out.print("Enter the second number: ");
        int b= sc.nextInt();

        findLCM(a, b);

        sc.close();
    }
}
