public class Q75 {
    public static void main(String[] args) {
        int[] arr = {1,3,4,6,7};
        System.out.println(findKthPositive(arr, 3));
    }
    public static int findKthPositive(int[] arr, int k) {
        int low=0, high=arr.length-1;
        while(high>=low){
            int mid = low+(high-low)/2;
            int missing = arr[mid]-(mid+1);

              if (missing < k)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return low+k;
    }
}
