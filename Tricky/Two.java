package Logic.Tricky;
import java.util.*;
public class Two {
    public static void check(int a, int b, int c){
        if((((a*a)+(b*b))==(c*c)) || (((a*a)+(c*c)==b*b)) || (((b*b)+(c*c))==(a*a))){
            System.out.println("The given triplet is a pythagorean triplet.");
        }else{
            System.out.println("The given triplet is not a given triplet.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the first value of triplet: ");
        int a= sc.nextInt();
        System.out.print("Enter the second value of triplet: ");
        int b=sc.nextInt();
        System.out.print("Enter the third value of triplet: ");
        int c = sc.nextInt();

        System.out.println("The given triplet is "+a +", "+b+", "+c);

        //method call
        check(a,b,c);
        sc.close();
    }
}
