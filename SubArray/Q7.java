//Find subarray with sum = K (positive numbers only)
public class Q7 {
    public static void main(String[] args) {
        int[] arr = { 7,3, 1, 5, 3, 6, 7, 3 };
        //System.out.println(findSubArray(arr, 12));
        int[] res = findSubArray(arr, 12);
        for (int i : res) {
            System.out.print(i+" ");
        }
    }

    public static int[] findSubArray(int[] arr, int k) {
        int start = 0;
        int sum = 0;
        int size=0;
        int [] arr1;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];
            while (sum > k) {
                sum -= arr[start++];
            }

            if(sum==k ){
                arr1= new int[end- start+1];
                int j=0;
                for (int i = start; i <= end; i++) {
                    arr1[j++]=arr[i];
                }
                return arr1;
            }
        }

        return new int[]{-1,-1};
    }
}
