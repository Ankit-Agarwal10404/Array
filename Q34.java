<<<<<<< HEAD
// Q:34 For the given array of 0’s, 1’s and 2’s Sort the elements(Without Sorting).
// i/p: [0, 2, 0, 1, 2, 1, 0, 2]
// o/p: [0, 0, 0, 1, 1, 2, 2, 2]
class Q34{
	public static void main(String[] args) {
		int[] arr = {0,1,0,1,2,1,2};
		display(arr);
		moveZeroesAtLeftOneAtRight(arr);
		display(arr);

	}

	public static void moveZeroesAtLeftOneAtRight(int[] nums) {
        int countZero=0,countOne=0 , countTwo=0;
		for (int i : nums) {
			if (i==0) {
				countZero++;
			}else if(i==1){
				countOne++;
			}else{
				countTwo++;
			}
		}

		for (int i = 0; i < nums.length; i++) {
			if(i<countZero){
				nums[i]=0;
			}else if (i<countZero+countOne) {
				nums[i]=1;
			}else{
				nums[i]=2;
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
// Q:34 For the given array of 0’s, 1’s and 2’s Sort the elements(Without Sorting).
// i/p: [0, 2, 0, 1, 2, 1, 0, 2]
// o/p: [0, 0, 0, 1, 1, 2, 2, 2]
class Q34{
	public static void main(String[] args) {
		int[] arr = {0,1,0,1,2,1,2};
		display(arr);
		moveZeroesAtLeftOneAtRight(arr);
		display(arr);

	}

	public static void moveZeroesAtLeftOneAtRight(int[] nums) {
        int countZero=0,countOne=0 , countTwo=0;
		for (int i : nums) {
			if (i==0) {
				countZero++;
			}else if(i==1){
				countOne++;
			}else{
				countTwo++;
			}
		}

		for (int i = 0; i < nums.length; i++) {
			if(i<countZero){
				nums[i]=0;
			}else if (i<countZero+countOne) {
				nums[i]=1;
			}else{
				nums[i]=2;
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
