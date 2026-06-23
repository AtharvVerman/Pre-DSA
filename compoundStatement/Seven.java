package Logic.compoundStatement;
import java.util.*;

public class Seven{
    public static void numberWord(int a){
        switch (a) {
            case 0:
                System.out.println("Zero");
                break;
            case 1:
                System.out.println("One");
                break;
            case 2:
                System.out.println("Two");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("Four");
                break;
            case 5:
                System.out.println("Five");
                break;
            case 6:
                System.out.println("Six");
                break;
            case 7:
                System.out.println("Seven");
                break;
            case 8:
                System.out.println("Eight");
                break;
            case 9:
                System.out.println("Nine");
                break;
            default:
                System.out.println("Please check the entered digit.");
                break;
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a digit(0-9): ");
        int a= sc.nextInt();

        //calling function
        numberWord(a);
        sc.close();
    }
}