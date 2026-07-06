//Sum of each subarray.

import java.util.ArrayList;
import java.util.List;

public class Q5 {
    public static void main(String[] args) {
        int[] arr = { 3, 1, 5, 3, 6, 7, 3 };
        allSubArraySum(arr);
    }

    public static void allSubArraySum(int[] arr) {
        
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int sum =0;
            for (int j = i; j < arr.length; j++) {
                sum = sum + arr[j];
            }
            list.add(sum);
        }

        System.out.println(list);
    }
}
