
public class second_largest {

    public static void main(String[] args) {
        int a[]={1, 2, 3, 5, 4};
        
        int largest=a[0];
        int secondLargest=a[0];
        for(int i=1; i<a.length; i++){
            if(largest<a[i]){
                secondLargest=largest;
                largest=a[i];
            }
            else if(a[i]>secondLargest && a[i]<largest){
                secondLargest=a[i];
            }
        }
        System.out.println("The second largest element is "+secondLargest);
    }
}
