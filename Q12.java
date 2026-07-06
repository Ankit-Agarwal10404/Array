<<<<<<< HEAD
//Q:12 Max Consecutive Ones from array o and 1 value

class Q12 {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 0, 0, 1, 1, 1 };

        System.out.print("total count of One is : " + maxConsecutiveOneInAnArray(arr));
    }

    public static int maxConsecutiveOneInAnArray(int[] nums) {
        int count = 0, maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 1) {
                count = 0;
            } else {
                count++;
                // if(count>maxCount)
                // maxCount=count;
                // }
                maxCount = Math.max(maxCount, count);
            }
        }
        return maxCount;

    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
=======
//Q:12 Max Consecutive Ones from array o and 1 value

class Q12 {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 0, 0, 1, 1, 1 };

        System.out.print("total count of One is : " + maxConsecutiveOneInAnArray(arr));
    }

    public static int maxConsecutiveOneInAnArray(int[] nums) {
        int count = 0, maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 1) {
                count = 0;
            } else {
                count++;
                // if(count>maxCount)
                // maxCount=count;
                // }
                maxCount = Math.max(maxCount, count);
            }
        }
        return maxCount;

    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
}