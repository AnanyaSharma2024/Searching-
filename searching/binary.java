package searching;

public class binary {
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,7};
        int k = 6;
        int left = 0;
        int right = arr.length-1;
        int pos = -1;
        int mid =0;
        
        while(left<=right){
            mid = (left + right)/2;
            if(arr[mid] == k){//FOUND AT MID 
                pos = mid;
                break;
            }
            else if(arr[mid] < k){
                left = mid + 1;//MOVE LEFT
            }
            else{
                right = mid - 1;//MOVE RIGHT
            }
        }
        if(pos != -1){
            System.out.println("Found at pos"+pos);
        }
        else{
            System.out.println("Not found");
        }
    }
}