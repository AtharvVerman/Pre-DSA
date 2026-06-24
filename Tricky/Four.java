package Logic.Tricky;
import java.util.*;

public class Four {
    public static void angle(int minute, int hour){
        double hourDegree= (hour*30) + (0.5 *minute);
        double minuteDegree= (minute*6);
        double absDegree= Math.abs(minuteDegree- hourDegree);
        double degree= Math.min(absDegree, 360-absDegree);
        System.out.println("Angle between minute and hour hand is "+degree);
    }

    //main method
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the hour value: ");
        int hour= sc.nextInt();
        System.out.print("Enter the minute value: ");
        int minute= sc.nextInt();

        //calling methode to check the angle
        angle(minute, hour);
        sc.close();
    }
}
