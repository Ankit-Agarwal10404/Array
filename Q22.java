<<<<<<< HEAD
// Q:22
// WAJP to rotate each element of an array by one position in right side.
// Original array:
// 10 20 30 40 50 60 70
// Rotated array:
// 70 10 20 30 40 50 6


public class Q22{
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};
        display(arr);
        arr=rotateRightByOne(arr);
        display(arr);

    }

   
    public static int[] rotateRightByOne(int[] arr){
        int temp=arr[arr.length-1];
        for (int i = arr.length-1; i > 0; i--) {
            arr[i]=arr[i-1];
        }
        arr[0]=temp;
        return arr;
    }



     public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}
=======
// Q:22
// WAJP to rotate each element of an array by one position in right side.
// Original array:
// 10 20 30 40 50 60 70
// Rotated array:
// 70 10 20 30 40 50 6


public class Q22{
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};
        display(arr);
        arr=rotateRightByOne(arr);
        display(arr);

    }

   
    public static int[] rotateRightByOne(int[] arr){
        int temp=arr[arr.length-1];
        for (int i = arr.length-1; i > 0; i--) {
            arr[i]=arr[i-1];
        }
        arr[0]=temp;
        return arr;
    }



     public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
