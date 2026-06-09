package Logic.compoundStatement;
import java.util.*;

public class Three {

    //method to arrange the array int ascending order.
    public static void order(int arr[], int n){
        for(int i=0; i<n; i++){
            for(int j = i+1; j<n; j++){
                if(arr[j]<arr[i]){
                    int temp= arr[i];
                    arr[i]= arr[j];
                    arr[j]= temp;
                }
            }
        }
        System.out.print("Sorted array: ");
        for(int i=0 ; i<n ; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    //method to find the median of the arranged array.
    public static double median(int arr[], int n){
        if(n%2!=0){
            int t= n/2;
            return arr[t];
        }else{
            return ((arr[n/2]+arr[n/2-1])/2.0);
        }
    }

    //main method.
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of element required in the array: ");
        int n= sc.nextInt();
        int arr[]= new int[n];

        System.out.print("Enter "+n+" element of the array: ");
        for(int i=0; i<n ; i++){
            arr[i]=sc.nextInt();
        }

        //calling method to arrange the array.
        order(arr, n);

        //calling and storing the median value.
        double m= median(arr, n);
        System.out.println("Medain of the given array: "+m);
        sc.close();
    }
}
