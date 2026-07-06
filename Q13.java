<<<<<<< HEAD
//Q:13 Max consecutive 1 in any array  6 1 1 1 7 7 1 1 1 

class Q13 {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 3, 5, 1, 1, 1 };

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
//Q:13 Max consecutive 1 in any array  6 1 1 1 7 7 1 1 1 

class Q13 {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 3, 5, 1, 1, 1 };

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