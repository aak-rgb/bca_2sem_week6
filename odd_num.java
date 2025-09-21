
public class odd_num {
    public static void main(String[] args) {
        System.out.println("The odd numbers between 1and 99:");
        for(int num=1; num<=99; num++){
           if(num%2 !=0){
               System.out.print(num+", ");
            }
        }
    }
}