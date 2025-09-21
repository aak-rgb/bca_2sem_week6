
public class prime0not {

    public static void main(String[] args) {
       int n=9;
       int c=0;
       for(int i=1; i<=n; i++){
            if(n%i==0){
               c++;
            }
        }
       if(c==2){
           System.out.println("The given number is prime");
       }
       else{
           System.out.println("The given number is not prime");
       }
    }
       
}
    

