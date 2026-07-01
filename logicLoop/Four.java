package Logic.logicLoop;

public class Four {
    public static void main(String[] args) {
        System.out.println("Pelindrome number between (1-500): ");
        for(int i=1; i<=500; i++){
            int temp= i;
            int rev=0;
            while(temp!=0){
                int rem=temp%10;
                temp/=10;
                rev= rev*10+rem;
            }
            if(i==rev){
                System.out.print(i+", ");
            }
        }
    }
}
