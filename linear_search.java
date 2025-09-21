
public class linear_search {
    public static void main(String[] args) {
        int a[]= {1, 2, 3, 4, 5};
        int key= 10;
        int i;
        boolean ispresent=false;
        for(i=0; i<a.length; i++){
            if(a[i]==key){
                ispresent=true;
                break;
            } 
        }
        if(ispresent){
            System.out.println("The element is found at index: "+ i);
        }
        else{
            System.out.println("The element is not present in the array");
        }
    }
    
}
