public class Q86 {
    //merge array
    public static void main(String[] args) {
        int[] arr= new int[]{3,6,2,4,6,2};
        int[] arr2 = new int[]{3,6,4,3,7,5};
        int[] res=merge(arr,arr2);

        for (int i : res) {
            System.out.print(i+" ");
        }

    }

    public static int[] merge(int[]a, int[]b){
        int[] res = new int[a.length+b.length];
        int indx=0;
        for (int i : a) {
            res[indx++] = i;
        }

        for (int i : b) {
            res[indx++] = i;
        }

        return res;

    }
    
}
