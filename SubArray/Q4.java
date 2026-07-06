//Minimum sum subarray 

public class Q4 {
    public static void main(String[] args) {
        int[] arr = { 3, 1, 5, 3, 6, 7, 3 };
        System.out.println(minSubArray(arr));
    }

    public static int minSubArray(int[] nums) {
        int min = nums[0];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            min = Math.min(min, sum);
            if (sum < 0) {
                sum = 0;
            }
        }
        return min;

    }

}
