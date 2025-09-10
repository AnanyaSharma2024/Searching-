package searching;

public class rotated {
    public static void main(String[] args){
        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        int result = Search(arr, target);
        System.out.println("Target found at index: " + result);
    }

    public static int Search(int arr[], int target){
        int lo = 0;
        int hi = arr.length - 1;

        while (lo <= hi) {
            int mid = (lo + hi) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            // Left half is sorted (UPPER LINE)
            if (arr[lo] <= arr[mid]) {
                if (arr[lo] <= target && target < arr[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
            // Right half is sorted(LOWER LINE)
            else {
                if (arr[mid] < target && target <= arr[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }

        return -1; // If not found
    }
}
