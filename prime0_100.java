
public class prime0_100 {
    public static void main(String[] args) {
        System.out.println("The prime numbers between 0 and 100:");
        for(int num=0; num<=100; num++){
            int count=0;
            if(num<2){
               continue;
            }
            for(int i=2; i<num; i++){
                if(num%i==0){
                    count++;
                }
            }
            if(count==0){
                System.out.print(num+", ");
            }
        }
    }
    
}
