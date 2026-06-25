package Logic.Tricky;
import java.util.*;
public class Ten {
    public static void findCentury(int year){
        int century= (year-1)/100+1;
        if(century%10==1){
            System.out.println(century+"st Century");
        }else if(century%10==2){
            System.out.println(century+"nd Century");
        }else if(century%10==3){
            System.out.println(century+"rd Century");
        }else{
            System.out.println(century+"th Century");
        }
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year= sc.nextInt();

        //calling method
        findCentury(year);
        sc.close();
    }
}
