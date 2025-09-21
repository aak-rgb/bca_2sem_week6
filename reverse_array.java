
public class reverse_array {
    public static void main(String[] args){
        int a[]= {1, 2, 3, 4, 5};
        int b[]=new int[a.length];
        int j=0;
        for(int i=a.length-1; i>=0; i--){
            b[j]=a[i];
            j++;
        }
        System.out.println("The reversed array:");
        for(int i=0; i<b.length; i++){
            System.out.print(b[i]+ ", ");
        }
    }
}
