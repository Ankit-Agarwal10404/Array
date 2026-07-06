//Given an array and an integer K, find the length of the longest subarray whose sum is exactly K.
public class LargestSubArrayOfSumK {

    public int lenOfLongSubarr(int[] arr, int k) {
        int i = 0, j = 0;
        int sum = 0;
        int maxLen = 0;

        while (j < arr.length) {
            sum += arr[j];

            while (sum > k) {
                sum -= arr[i];
                i++;
            }

            if (sum == k) {
                maxLen = Math.max(maxLen, j - i + 1);
            }

            j++;
        }

        return maxLen;
    }
}
