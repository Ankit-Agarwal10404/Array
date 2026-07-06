<<<<<<< HEAD
//Q:11 Product of Array Except Self

public class Q11 {
    public static void main(String[] args) {
        int[] arr1 = new int[] { 1, 3, 5, 7, 9,0,0 };
        disp(arr1);
        arr1 =  productExceptSelf(arr1);
        disp(arr1);

    }

    public static int[] productExceptSelf(int[] nums) {
        int countZero = 0, product = 1;
        for (int x : nums) {
            if (x == 0)
                countZero++;

            if (x != 0)
                product = product * x;
        }

        for (int i = 0; i < nums.length; i++) {
            if (countZero > 1) {
                nums[i] = 0;
            } else if (countZero == 1) {
                if (nums[i] == 0) {
                    nums[i] = product;
                } else
                    nums[i] = 0;
            } else
                nums[i] = product / nums[i];
        }
        return nums;
    }


    public static void disp(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
=======
//Q:11 Product of Array Except Self

public class Q11 {
    public static void main(String[] args) {
        int[] arr1 = new int[] { 1, 3, 5, 7, 9,0,0 };
        disp(arr1);
        arr1 =  productExceptSelf(arr1);
        disp(arr1);

    }

    public static int[] productExceptSelf(int[] nums) {
        int countZero = 0, product = 1;
        for (int x : nums) {
            if (x == 0)
                countZero++;

            if (x != 0)
                product = product * x;
        }

        for (int i = 0; i < nums.length; i++) {
            if (countZero > 1) {
                nums[i] = 0;
            } else if (countZero == 1) {
                if (nums[i] == 0) {
                    nums[i] = product;
                } else
                    nums[i] = 0;
            } else
                nums[i] = product / nums[i];
        }
        return nums;
    }


    public static void disp(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
