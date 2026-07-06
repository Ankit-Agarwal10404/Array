<<<<<<< HEAD
//Q14 Max consecutive n in any array

class Q14 {
    public static void main(String[] args) {
        int[] arr = { 6,1,1, 1, 7, 7, 1, 7 , 7,7, 1,1 };
        int n=7;

        System.out.print("total count of One is : " + maxConsecutiveNInAnArray(n,arr));
    }

    public static int maxConsecutiveNInAnArray(int n ,int[] nums) {
        int count = 0, maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != n) {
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
//Q14 Max consecutive n in any array

class Q14 {
    public static void main(String[] args) {
        int[] arr = { 6,1,1, 1, 7, 7, 1, 7 , 7,7, 1,1 };
        int n=7;

        System.out.print("total count of One is : " + maxConsecutiveNInAnArray(n,arr));
    }

    public static int maxConsecutiveNInAnArray(int n ,int[] nums) {
        int count = 0, maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != n) {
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