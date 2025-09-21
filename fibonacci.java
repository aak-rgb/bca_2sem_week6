
public class fibonacci {
    public static void main(String[] args){
        int N=10;
        int first=0;
        int second=1;
        for(int i=1; i<=N-2; i++){
            if(i==1){
                System.out.print(first+ ", ");
            }
            if(i==2){
                System.out.print(second+", ");
            }
            int third =first+second;
            System.out.print(third+", ");
            first=second;
            second=third;
        }
    }
}
