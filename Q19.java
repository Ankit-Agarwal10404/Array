<<<<<<< HEAD
//Q:19 two sum

import java.util.HashMap;
import java.util.Map;

class Q19{
    public static void main(String[] args){
        int[] arr={2,7,11,15};
        int[] result = twoSum(arr,9);
        display(result);
        
    }
    public static int[] twoSum(int[]arr,int target){
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = target-arr[i];
            if(mp.containsKey(complement)){
                return new int[]{mp.get(complement),i};
            }
            mp.put(arr[i],i);
        }


        return new int[]{};
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
=======
//Q:19 two sum

import java.util.HashMap;
import java.util.Map;

class Q19{
    public static void main(String[] args){
        int[] arr={2,7,11,15};
        int[] result = twoSum(arr,9);
        display(result);
        
    }
    public static int[] twoSum(int[]arr,int target){
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = target-arr[i];
            if(mp.containsKey(complement)){
                return new int[]{mp.get(complement),i};
            }
            mp.put(arr[i],i);
        }


        return new int[]{};
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
}