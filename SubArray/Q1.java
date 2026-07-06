//Q:1 Print all subarrays of an array.

public class Q1 {
    public static void main(String[] args) {
        int[] arr = { 3, 1, 5, 3, 6, 7, 3 };
        printSubArray(arr);
    }

    public static void printSubArray(int[] arr) {
        String str = "";
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int j2 = i; j2 <= j; j2++) {
                    System.out.print(arr[j2]);
                }
                System.out.println();
            }
            
        }
    }
}