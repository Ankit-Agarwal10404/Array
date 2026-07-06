<<<<<<< HEAD
//Q:8 Difference Between Element Sum and Digit Sum of an Array

public class Q8 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{101,34,51,7,9};
        int result = differenceOfSum(arr1);
        System.out.println(result);
      

    }
    public static int differenceOfSum(int[] nums) {
        int sum=0;
        int digitSum=0;
        for(int x:nums){
            sum=sum+x;
            while(x>0){
                int num= x%10;
                x = x/10;
                
                digitSum = num+digitSum;
            }
        }
        return sum-digitSum;
    }

     public static void disp(int[] arr){
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
=======
//Q:8 Difference Between Element Sum and Digit Sum of an Array

public class Q8 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{101,34,51,7,9};
        int result = differenceOfSum(arr1);
        System.out.println(result);
      

    }
    public static int differenceOfSum(int[] nums) {
        int sum=0;
        int digitSum=0;
        for(int x:nums){
            sum=sum+x;
            while(x>0){
                int num= x%10;
                x = x/10;
                
                digitSum = num+digitSum;
            }
        }
        return sum-digitSum;
    }

     public static void disp(int[] arr){
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
