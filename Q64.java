<<<<<<< HEAD
// Q:64 majority elements
//nut it will exceed memory for too big size data into array
public class Q64 {
    public static void main(String[] args) {
        int[] arr = { 21, 4, 5, 4, 23, 4 };
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        System.out.println(majorityElement(arr));

    }

    public static int majorityElement(int[] arr) {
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
        int n = arr.length / 2;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > n)
                return i + min;
        }
        return -1;
    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
=======
// Q:64 majority elements
//nut it will exceed memory for too big size data into array
public class Q64 {
    public static void main(String[] args) {
        int[] arr = { 21, 4, 5, 4, 23, 4 };
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        System.out.println(majorityElement(arr));

    }

    public static int majorityElement(int[] arr) {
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
        int n = arr.length / 2;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > n)
                return i + min;
        }
        return -1;
    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
