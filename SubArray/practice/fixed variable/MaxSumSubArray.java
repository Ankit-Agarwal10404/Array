class MaxSumSubArray {
    public int maxSubarraySum(int[] arr, int k) {
        int i = 0, j = 0;
        int sum = 0, maxSum;

        while(j < k){
            sum += arr[j];
            j++;
        }

        maxSum = sum;

        while(j < arr.length){
            sum += arr[j];
            sum -= arr[i];

            maxSum = Math.max(maxSum, sum);

            i++;
            j++;
        }

        return maxSum;
    }
}