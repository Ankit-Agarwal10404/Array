//Maximum sum subarray

public class Q3 {
    public static void main(String[] args) {
        int[] arr = { 3, 1, 5, 3, 6, 7, 3 };
        System.out.println(maxSubArray(arr));
    }

    //used for both positive and negative values
    //if every number is positive then we can remove the if confition
    public static int maxSubArray(int[] nums) {
        int max = nums[0];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            max = Math.max(max, sum);
            if (sum < 0) {
                sum = 0;
            }
        }
        return max;

    }
}
