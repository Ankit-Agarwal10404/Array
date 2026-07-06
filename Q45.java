<<<<<<< HEAD
// Q:45 WAJP to print Second biggest element of the array.
// int[] a = {80, 80, 43, 50, 38, 63, 58, 80};
// o/p 63

public class Q45 {
    public static void main(String[] args) {
        int[] arr = {99,99,32,54,23,7,54,23,96,35};
        display(arr);
        System.out.println("Second Biggest value is : "+getSecondBiggest(arr));
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

    public static int getSecondBiggest(int[] arr){
         int big = Integer.MIN_VALUE;
        int secondBiggest = Integer.MIN_VALUE;
        for (int i : arr) {
            if(i>big){
                secondBiggest = big;
                big = i;
            }else if(i!=big && i>secondBiggest){
                secondBiggest=i;
            }
        }
        return secondBiggest;
    }

}
=======
// Q:45 WAJP to print Second biggest element of the array.
// int[] a = {80, 80, 43, 50, 38, 63, 58, 80};
// o/p 63

public class Q45 {
    public static void main(String[] args) {
        int[] arr = {99,99,32,54,23,7,54,23,96,35};
        display(arr);
        System.out.println("Second Biggest value is : "+getSecondBiggest(arr));
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

    public static int getSecondBiggest(int[] arr){
         int big = Integer.MIN_VALUE;
        int secondBiggest = Integer.MIN_VALUE;
        for (int i : arr) {
            if(i>big){
                secondBiggest = big;
                big = i;
            }else if(i!=big && i>secondBiggest){
                secondBiggest=i;
            }
        }
        return secondBiggest;
    }

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
