package Logic.logicLoop;
import java.util.*;

public class Six {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n= sc.nextInt();
        for(int i=1; i<=n; i++){
            int place=1;
            int count=0;
            int binary=0;
            int temp=i;
            while(temp!=0){
                int b= temp%2;
                if( b==1){
                    count++;
                }
                binary= binary+b*place;
                place*=10;
                temp/=2;
            }
            if(count%2==0){
                System.out.println(i+" "+binary);
                System.out.println("Even number of 1 for "+i);
            }
            
        }
        sc.close();

    }
}
