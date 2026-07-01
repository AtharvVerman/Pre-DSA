package Logic.logicLoop;

public class One {
    public static void main(String[] args) {
        for(int i=1; i<=100; i++){
            int temp=i;
            int sum=0;
            while(temp!=0){
                sum+=temp%10;
                temp/=10;
            }
            if(sum%2==0){
                System.out.println(i+" "+sum);
            }
        }
    }
}
