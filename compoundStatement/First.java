package Logic.compoundStatement;
import java.util.*;

public class First {
    public static void check(char ch){
        if(ch>='0' && ch<='9'){
            System.out.println("The given character is a digit.");
        }else if(ch>='a' && ch<='z' || ch>='A' && ch<='Z'){
            System.out.println("The given character is a letter.");
        }else{
            System.out.println("The given character is neither a letter nor a digit.");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the character: ");
        String a= sc.next();
        char b= a.charAt(0);
        check(b);
        sc.close();
    }
}
