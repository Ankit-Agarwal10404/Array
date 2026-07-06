<<<<<<< HEAD
// Q68 Given an integer array nums, in which exactly two elements appear only once and 
// all the other elements appear exactly twice. Find the two elements that appear only once. You can return the answer in any order.

import java.util.HashMap;

public class Q68 {
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,2,5};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        int[] result = singleNumber(arr);

    }

    public static int[] singleNumber(int[] arr) {
        int max = arr[0], min = arr[0];
        for (int i : arr) {
            if (i > max)
                max = i;
            else if (i < min)
                min = i;
        }

        int[] freq = new int[max - min + 1];
        for (int i : arr) {
            freq[i - min]++;
        }

        int[] resultArr = new int[2];
        int indx = 0;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] == 1)
                resultArr[indx++] = i + min;
        }
        return resultArr;
    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

//IF INSERTION ORDER IS NOT REQUIRED FOR OUTPUT
    public int[] singleNumber(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[] result = new int[2];
        int index = 0;

        // Find numbers appearing once
        for (int num : map.keySet()) {
            if (map.get(num) == 1) {
                result[index++] = num;
            }
        }

        return result;
    }

//USED FOR MAINTAIN THE INSERTION ORDER USIN LOOP ON ARRAY
    public int[] singleNumber(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[] result = new int[2];
        int index = 0;

        // Find numbers appearing once
        for (int num : map.keySet()) {
            if (map.get(num) == 1) {
                result[index++] = num;
            }
        }

        return result;
    }

}
=======
// Q68 Given an integer array nums, in which exactly two elements appear only once and 
// all the other elements appear exactly twice. Find the two elements that appear only once. You can return the answer in any order.
public class Q68 {
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,2,5};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        int[] result = singleNumber(arr);

    }

    public static int[] singleNumber(int[] arr) {
        int max = arr[0], min = arr[0];
        for (int i : arr) {
            if (i > max)
                max = i;
            else if (i < min)
                min = i;
        }

        int[] freq = new int[max - min + 1];
        for (int i : arr) {
            freq[i - min]++;
        }

        int[] resultArr = new int[2];
        int indx = 0;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] == 1)
                resultArr[indx++] = i + min;
        }
        return resultArr;
    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
