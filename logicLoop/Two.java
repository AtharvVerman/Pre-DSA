package Logic.logicLoop;

public class Two {
    public static void main(String[] args) {
        for(int i=1; i<=500; i++){
            int temp=i;
            if(temp%7==0 && temp%5!=0){
                System.out.println(temp);
            }
        }
    }
    
}
