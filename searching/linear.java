package searching;

public class linear {
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,7};
        int k = 6;
        boolean found = false;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == k){
            System.out.println("Found at position"+i);
            found = true;
            break;
            }
        }
        if(!found){
            System.out.println("not found");
        }
    }
}
