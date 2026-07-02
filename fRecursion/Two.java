package Logic.fRecursion;

public class Two {
    public static void printNum(int i, int n){
        // int i=1;
        if(i==n){
            System.out.print(i);
            return;
        }
        System.out.print(i+", ");
        printNum(i+1, n);
    }
    public static void main(String[] args) {
        printNum(1, 10);
    }
    
}
