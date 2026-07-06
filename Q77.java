<<<<<<< HEAD

// Q77 leetcode 2729. Check if The Number is Fascinating

public class Q77{
    static int a;
    public static void main(String[] args) {
        int num = 50;

        boolean arr = isFascinating(num);
        System.out.println(arr);
       
    }

    public static boolean isFascinating(int n) {

        String str = "" + n + (2 * n) + (3 * n);

        if(str.length() != 9)
            return false;

        int[] res = new int[10];

        for(char c : str.toCharArray()){
            int digit = c - '0';

            if(digit == 0)
                return false;

            res[digit]++;
        }

        for(int i = 1; i <= 9; i++){
            if(res[i] != 1)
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

// Q77 leetcode 2729. Check if The Number is Fascinating

public class Q77{
    static int a;
    public static void main(String[] args) {
        int num = 50;

        boolean arr = isFascinating(num);
        System.out.println(arr);
       
    }

    public static boolean isFascinating(int n) {

        String str = "" + n + (2 * n) + (3 * n);

        if(str.length() != 9)
            return false;

        int[] res = new int[10];

        for(char c : str.toCharArray()){
            int digit = c - '0';

            if(digit == 0)
                return false;

            res[digit]++;
        }

        for(int i = 1; i <= 9; i++){
            if(res[i] != 1)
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
