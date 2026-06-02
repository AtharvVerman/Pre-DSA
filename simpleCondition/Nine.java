package Logic.simpleCondition;
import java.util.*;
public class Nine {
    public static void check(char a){
        if(a=='a' || a=='e' || a=='i'|| a=='o'|| a=='u'){
            System.out.println("The character entered is vowel.");
        }else{
            System.out.println("The character entered is not a vowel.");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a character: ");
        String a=sc.next();
        char b= a.charAt(0);
        check(b);
        sc.close();
    }
}
