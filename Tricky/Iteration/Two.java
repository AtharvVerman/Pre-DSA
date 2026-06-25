package Logic.Tricky.Iteration;

public class Two {
    public static void printEven(){
        System.out.println("Even numbers between 1-100: ");
        for(int i=1; i<=100; i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
    }

    //main method
    public static void main(String args[]){
        printEven();
    }
}
