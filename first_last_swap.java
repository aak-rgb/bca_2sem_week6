
public class first_last_swap {

    public static void main(String[] args) {
        int a[]={2,3,4,5,1};
        System.out.println("Array Before Swapping is:");
       for(int i=0;i<a.length;i++){
           System.out.print(a[i]+",");
       }
        int temp=a[0];
        a[0]=a[a.length-1];
        a[a.length-1]=temp;
       System.out.println();
       System.out.println("After Swapping Array is:");
       for(int e:a){
           System.out.print(e+",");
       }
        System.out.println();
    }
}
