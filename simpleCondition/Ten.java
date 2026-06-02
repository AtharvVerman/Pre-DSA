package Logic.simpleCondition;
import java.util.*;
public class Ten {
    public static void check(char a){
        if(a>='a' && a<='z'){
            System.out.println("The given character is in lowercase.");
        }else if(a>='A' && a<='Z'){
            System.out.println("The given character is in uppercase.");
        }else if(a>='0' && a<='9'){
            System.out.println("The given character is a digit.");
        }else{
            System.out.println("The given character is a special character.");
        }
    }

    //main
    public static void main(String arga[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a character: ");
        String a= sc.next();
        char b= a.charAt(0);
        check(b);
        sc.close();
    }
}
