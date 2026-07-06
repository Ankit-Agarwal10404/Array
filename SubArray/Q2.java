//Count total number of subarrays

public class Q2 {
    public static void main(String[] args) {
        int[] arr = { 3, 1, 5, 3, 6, 7, 3 };
        System.out.println(countSubArray(arr));
    }

    public static int countSubArray(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                count++;
            }

        }
        return count;
    }
}
