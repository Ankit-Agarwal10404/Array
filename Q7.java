<<<<<<< HEAD
//Q:7Running Sum of 1d Arra

public class Q7 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{1,3,5,7,9};
        runningSum(arr1);
        disp(arr1);

    }
    public static int[] runningSum(int[] nums) {
        for(int i =1 ; i<nums.length; i++){
            nums[i]= nums[i-1]+nums[i];
        }

        return nums;
    }

     public static void disp(int[] arr){
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
=======
//Q:7Running Sum of 1d Arra

public class Q7 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{1,3,5,7,9};
        runningSum(arr1);
        disp(arr1);

    }
    public static int[] runningSum(int[] nums) {
        for(int i =1 ; i<nums.length; i++){
            nums[i]= nums[i-1]+nums[i];
        }

        return nums;
    }

     public static void disp(int[] arr){
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
