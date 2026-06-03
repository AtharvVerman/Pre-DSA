package Logic.nestedCondition;
import java.util.*;
public class Eight {
    public static void check(char a){
        if(a>='a' && a<='m'){
            System.out.println("The character lies between 'a-m'.");
        }else if(a>='n' && a<='z'){
            System.out.println("The character lies between 'n-z'.");
        }else{
            System.out.println("Enter correct character.");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the character to check: ");
        String a= sc.next();
        char b= a.charAt(0);
        
        //method call
        check(b);
        sc.close();
    }
}
