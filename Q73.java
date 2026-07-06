<<<<<<< HEAD

// Q73 Given an integer n, return an array ans of length n + 1 such that
//  for each i (0 <= i <= n), ans[i] is the number of 1's in the binary representation of i.
// Input: n = 5
// Output: [0,1,1,2,1,2]
// Explanation:
// 0 --> 0
// 1 --> 1
// 2 --> 10
// 3 --> 11
// 4 --> 100
// 5 --> 101
public class Q73{
    static int a;
    public static void main(String[] args) {
        int num = 5;

        int[] arr = countBits(num);
        display(arr);
       
    }

    public static int[] countBits(int n) {
        int[] resultArray = new int[n+1];
        for(int i=0;i<=n;i++){
            String bitString = binaryConvert(i);
            resultArray[i] = countOneBit(bitString);
        }
        return resultArray;
    }

    public static String binaryConvert(int n){
         String res="";
        while(n != 0){
            res = res+(n%2);
            n=n/2;
        }

        return res;
    }

    public static int countOneBit(String res){
        int count=0;
        
        for(int i=0; i<res.length();i++){
            if(res.charAt(i)=='1')
                count++;
        }
        return count;
    }


    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
=======

// Q73 Given an integer n, return an array ans of length n + 1 such that
//  for each i (0 <= i <= n), ans[i] is the number of 1's in the binary representation of i.
// Input: n = 5
// Output: [0,1,1,2,1,2]
// Explanation:
// 0 --> 0
// 1 --> 1
// 2 --> 10
// 3 --> 11
// 4 --> 100
// 5 --> 101
public class Q73{
    static int a;
    public static void main(String[] args) {
        int num = 5;

        int[] arr = countBits(num);
        display(arr);
       
    }

    public static int[] countBits(int n) {
        int[] resultArray = new int[n+1];
        for(int i=0;i<=n;i++){
            String bitString = binaryConvert(i);
            resultArray[i] = countOneBit(bitString);
        }
        return resultArray;
    }

    public static String binaryConvert(int n){
         String res="";
        while(n != 0){
            res = res+(n%2);
            n=n/2;
        }

        return res;
    }

    public static int countOneBit(String res){
        int count=0;
        
        for(int i=0; i<res.length();i++){
            if(res.charAt(i)=='1')
                count++;
        }
        return count;
    }


    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
