package Logic.numLoop;

public class Seven {
    public static void printPrime(){
        boolean isPrime;
        int count = 0;
        System.out.println("Prime numbers between 1-100: ");
        for(int i=2; i<=100; i++){
            isPrime= true;
            for(int j= 2; j<= i/2; j++){
                if(i%j==0){
                    isPrime= false;
                }
            }
            if(isPrime){
                System.out.print(i+" ");
                count++;
            }
        }
        System.out.println("\nNumber of prime numbers: "+count);
    }

    //main method
    public static void main(String args[]){
        printPrime();
    }
}
