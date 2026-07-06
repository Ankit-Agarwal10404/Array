<<<<<<< HEAD
// Q:49 Kth Largest Element in an Array


public class Q49{
    public static void main(String[] args) {
        int[] arr = {3,2,1,5,6,4};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        int result = findKthLargest(arr,2);
        System.out.println(result);
    }

     public static int findKthLargest(int[] nums, int k) {
        //int[] freq = arrayFrequency(nums);
        int max = nums[0], min=nums[0];
        for (int i : nums) {
            if(i>max)
                max=i;
            else if(i<min)
                min=i;
        }
        int[] freq= new int[max-min+1];
        for (int i : nums) {
            freq[i-min]++;
        }

        for(int i = freq.length-1; i>=0;i--){
            k=k-freq[i];
            if(k<=0){
                return i+min;
            }
        }
        return -1;
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}


}
=======
// Q:49 Kth Largest Element in an Array


public class Q49{
    public static void main(String[] args) {
        int[] arr = {3,2,1,5,6,4};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        int result = findKthLargest(arr,2);
        System.out.println(result);
    }

     public static int findKthLargest(int[] nums, int k) {
        //int[] freq = arrayFrequency(nums);
        int max = nums[0], min=nums[0];
        for (int i : nums) {
            if(i>max)
                max=i;
            else if(i<min)
                min=i;
        }
        int[] freq= new int[max-min+1];
        for (int i : nums) {
            freq[i-min]++;
        }

        for(int i = freq.length-1; i>=0;i--){
            k=k-freq[i];
            if(k<=0){
                return i+min;
            }
        }
        return -1;
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}


}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
