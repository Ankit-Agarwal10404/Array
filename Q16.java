<<<<<<< HEAD
//Q:16 WAJP to reverse each element of the array.

public class Q16 {
    public static void main(String[] args) {
        int[] arr = { 10,20,30,40,50,60,70};
        display(arr);
        arr = reverseArray(arr);
        display(arr);
    }
    public static int[] reverseArray(int[] arr){
        int start=0;int end=arr.length-1;

        while(start<end){
            int temp=arr[start];
            arr[start] =arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }
     public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
=======
//Q:16 WAJP to reverse each element of the array.

public class Q16 {
    public static void main(String[] args) {
        int[] arr = { 10,20,30,40,50,60,70};
        display(arr);
        arr = reverseArray(arr);
        display(arr);
    }
    public static int[] reverseArray(int[] arr){
        int start=0;int end=arr.length-1;

        while(start<end){
            int temp=arr[start];
            arr[start] =arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }
     public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
