<<<<<<< HEAD
// Q:66 WAJP to print true if all the elements in the array are unique otherwise false.
public class Q66{
    public static void main(String[] args) {
        int[] arr = { 21, 42, 5, 42, 23, 41 };
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        System.out.println("All elements in array are unique? "+uniqueElements(arr));

    }

    public static boolean uniqueElements(int[] arr) {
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
            if (freq[i] >1 )
                return false;
        }
        return true;
    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
=======
// Q:66 WAJP to print true if all the elements in the array are unique otherwise false.
public class Q66{
    public static void main(String[] args) {
        int[] arr = { 21, 42, 5, 42, 23, 41 };
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        System.out.println("All elements in array are unique? "+uniqueElements(arr));

    }

    public static boolean uniqueElements(int[] arr) {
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
            if (freq[i] >1 )
                return false;
        }
        return true;
    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
