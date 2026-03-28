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
