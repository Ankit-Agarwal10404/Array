<<<<<<< HEAD
// Q:33WAJP the shift all 0’s to left and all 1’s to the right(Without Sorting).
// i/p: [0, 1, 1, 0, 0, 1, 0, 0]
// o/p: [0, 0, 0, 0, 0, 1, 1, 1]
class Q33{
	public static void main(String[] args) {
		int[] arr = {0,1,0,1,1};
		display(arr);
		moveZeroesAtLeftOneAtRight(arr);
		display(arr);

	}

	public static void moveZeroesAtLeftOneAtRight(int[] nums) {
        int countZero=0;
		for (int i : nums) {
			if (i==0) {
				countZero++;
			}
		}

		for (int i = 0; i < nums.length; i++) {
			if(i<countZero){
				nums[i]=0;
			}else{
				nums[i]=1;
			}
		}
    }

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
=======
// Q:33WAJP the shift all 0’s to left and all 1’s to the right(Without Sorting).
// i/p: [0, 1, 1, 0, 0, 1, 0, 0]
// o/p: [0, 0, 0, 0, 0, 1, 1, 1]
class Q33{
	public static void main(String[] args) {
		int[] arr = {0,1,0,1,1};
		display(arr);
		moveZeroesAtLeftOneAtRight(arr);
		display(arr);

	}

	public static void moveZeroesAtLeftOneAtRight(int[] nums) {
        int countZero=0;
		for (int i : nums) {
			if (i==0) {
				countZero++;
			}
		}

		for (int i = 0; i < nums.length; i++) {
			if(i<countZero){
				nums[i]=0;
			}else{
				nums[i]=1;
			}
		}
    }

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
