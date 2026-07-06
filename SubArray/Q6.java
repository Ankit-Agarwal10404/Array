//Check if a subarray with given sum exists.

public class Q6 {
    public static void main(String[] args) {
        int[] arr = { 3, 1, 5, 3, 6, 7, 3 };
        System.out.println(sumExists(arr, 100));
    }

    public static boolean sumExists(int[] arr, int k) {
        int sum = 0;
        int start = 0;
        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];
            while (sum > k && start < end) {
                sum -= arr[start];
            }
            if (sum == k)
                return true;
        }
        return false;
    }

}
