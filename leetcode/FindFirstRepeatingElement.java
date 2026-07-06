void main() {
    int[] arr = { 1,7,3,6,5,6 };
    System.out.println(pivotIndex(arr));
}

public int pivotIndex(int[] nums) {
    int totalSum = 0;
    for (int i : nums) {
        totalSum += i;
    }

    int left = 0;
    int right = 0;
    for (int i = 0; i < nums.length; i++) {
        right = totalSum - (nums[i] + left);
        if (left == right) {
            return i;
        }
        left += nums[i];
    }
    return -1;
}