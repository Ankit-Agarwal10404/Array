<<<<<<< HEAD
// Q:67 Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
public class Q67{
    public static void main(String[] args) {
        int[] arr = { 21, 42, 5, 42, 23, 41 };
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        System.out.println("All elements which freq 1 is "+singleNumber(arr));

    }

    public static int singleNumber(int[] arr) {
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


        for (int i = 0; i < freq.length; i++) {
            if (freq[i] == 1 )
                return i+min;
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
// Q:67 Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
public class Q67{
    public static void main(String[] args) {
        int[] arr = { 21, 42, 5, 42, 23, 41 };
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        System.out.println("All elements which freq 1 is "+singleNumber(arr));

    }

    public static int singleNumber(int[] arr) {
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


        for (int i = 0; i < freq.length; i++) {
            if (freq[i] == 1 )
                return i+min;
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
