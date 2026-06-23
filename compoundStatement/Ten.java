package Logic.compoundStatement;

import java.util.*;

public class Ten{
    public static void check(String a){
        boolean hasDigit=false;
        if(a.length()>=8){
            for(int i=0; i<a.length(); i++){
                char ch= a.charAt(i);
                if(Character.isDigit(ch)){
                   hasDigit= true;
                   break;
                }
            }
             // d=true;
            if(hasDigit){
                System.out.println("Valid Password");
            }else{
                System.out.println("Password has 8 character but no integer.");
            }
        }else{
            System.out.println("Password must contain 8 character and one integer.");
        }
    }

    //main
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a password: ");
        String pass= sc.next();

        //function call
        check(pass);
        sc.close();
    }
}