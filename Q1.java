<<<<<<< HEAD
//Q:1WAJP to swap two arrays.

public class Q1 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{4,2,7,4,2};
        int[] arr2 = new int[]{6,2,8,6,7}; 
        disp(arr1);
        disp(arr2);
       
         int[] temp = arr1;
        arr1=arr2;
        arr2=temp;
        disp(arr1);
        disp(arr2);
    }
   
    public static void disp(int[] arr){
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
=======
//Q:1WAJP to swap two arrays.

public class Q1 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{4,2,7,4,2};
        int[] arr2 = new int[]{6,2,8,6,7}; 
        disp(arr1);
        disp(arr2);
       
         int[] temp = arr1;
        arr1=arr2;
        arr2=temp;
        disp(arr1);
        disp(arr2);
    }
   
    public static void disp(int[] arr){
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
