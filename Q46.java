<<<<<<< HEAD
// Q:46 WAJP to print Second Smallest element of the array.
// int[] a= {80, 80, 43, 50, 38, 63, 58, 80};
// o/p 43

class Q46{
    public static void main(String[] args) {
        int[] a = {80, 80, 43, 50, 38, 63, 58, 80};

        int result = secondSmallest(a);
        System.out.println(result);
    }

    public static int secondSmallest(int[] arr){
        int smallest= Integer.MAX_VALUE;
        int secondSmallestNumber = Integer.MAX_VALUE;
        for (int i : arr) {
            if(i<smallest){
                secondSmallestNumber=smallest;
                smallest=i;
            }else if(i != smallest && secondSmallestNumber>i){
                secondSmallestNumber = i;
            }
        }
        return secondSmallestNumber;
    }

    public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}
=======
// Q:46 WAJP to print Second Smallest element of the array.
// int[] a= {80, 80, 43, 50, 38, 63, 58, 80};
// o/p 43

class Q46{
    public static void main(String[] args) {
        int[] a = {80, 80, 43, 50, 38, 63, 58, 80};

        int result = secondSmallest(a);
        System.out.println(result);
    }

    public static int secondSmallest(int[] arr){
        int smallest= Integer.MAX_VALUE;
        int secondSmallestNumber = Integer.MAX_VALUE;
        for (int i : arr) {
            if(i<smallest){
                secondSmallestNumber=smallest;
                smallest=i;
            }else if(i != smallest && secondSmallestNumber>i){
                secondSmallestNumber = i;
            }
        }
        return secondSmallestNumber;
    }

    public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
}