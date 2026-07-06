<<<<<<< HEAD
// Q:32WAJP to move all zeroes of an array to the end.
// i/p: [7, 0, 2, 6, 0, 4]
// o/p: [7, 2, 6, 4, 0, 0]
class Q32{
	public static void main(String[] args) {
		int[] arr = {0,1,0,3,12};
		display(arr);
		moveZeroes(arr);
		display(arr);

	}

	public static void moveZeroes(int[] nums) {
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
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
// Q:32WAJP to move all zeroes of an array to the end.
// i/p: [7, 0, 2, 6, 0, 4]
// o/p: [7, 2, 6, 4, 0, 0]
class Q32{
	public static void main(String[] args) {
		int[] arr = {0,1,0,3,12};
		display(arr);
		moveZeroes(arr);
		display(arr);

	}

	public static void moveZeroes(int[] nums) {
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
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
