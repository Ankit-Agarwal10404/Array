<<<<<<< HEAD
//Q:9Concatenation of Array

public class Q9{
    public static void main(String[] args) {
        int[] arr1 = new int[]{1,3,5,7,9};
        int[] result = getConcatenation(arr1);
        disp(result);
      

    }
    public static int[] getConcatenation(int[] nums) {
       int[] resultArray = new int[nums.length*2];
       for(int i =0; i<nums.length; i++){
            resultArray[i]=nums[i];
            resultArray[i+nums.length]=nums[i];

       } 

       return resultArray;
    }

     public static void disp(int[] arr){
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
=======
//Q:9Concatenation of Array

public class Q9{
    public static void main(String[] args) {
        int[] arr1 = new int[]{1,3,5,7,9};
        int[] result = getConcatenation(arr1);
        disp(result);
      

    }
    public static int[] getConcatenation(int[] nums) {
       int[] resultArray = new int[nums.length*2];
       for(int i =0; i<nums.length; i++){
            resultArray[i]=nums[i];
            resultArray[i+nums.length]=nums[i];

       } 

       return resultArray;
    }

     public static void disp(int[] arr){
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
