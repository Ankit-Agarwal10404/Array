//leetcode 2574 => Left and Right Sum Differences
void main() {
    int[] nums = {10,4,8,3};

    for (int i : leftRightDifference1(nums)) {
        System.out.println(i);
    }
}


//problem-> it takes o(n) space complexity
public int[] leftRightDifference(int[] nums) {
    int[] leftSum = new int[nums.length];
    int[] rightSum = new int[nums.length];
    int[] res = new int[nums.length];
    leftSum[0] = 0;
    rightSum[rightSum.length - 1] = 0;

    for (int i = rightSum.length - 2; i >= 0; i--) {
        rightSum[i] = rightSum[i + 1] + nums[i + 1];
    }

    for (int i = 1; i < leftSum.length; i++) {
        leftSum[i] = leftSum[i - 1] + nums[i - 1];
    }

    for (int i = 0; i < res.length; i++) {
        res[i] = Math.abs(leftSum[i] - rightSum[i]);
    }

    return res;

}


//resolve proble-> it takes o(1) space complexity
public int[] leftRightDifference1(int[] nums) {

    int totalSum = 0;

    // Find total sum
    for (int num : nums) {
        totalSum += num;
    }

    int leftSum = 0;

    int[] res = new int[nums.length];

    for (int i = 0; i < nums.length; i++) {

        // right sum
        int rightSum = totalSum - leftSum - nums[i];

        // store absolute difference
        res[i] = Math.abs(leftSum - rightSum);

        // update left sum
        leftSum += nums[i];
    }

    return res;
}