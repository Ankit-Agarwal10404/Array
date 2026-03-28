public class Q87 {
    public static void main(String[] args) {
        int[] arr= new int[]{20,30,50};
        int[] arr2 = new int[]{2,4,6,8,10};
        int[] res=merge(arr,arr2);

        for (int i : res) {
            System.out.print(i+" ");
        }
    }


    public static int[] merge(int[]a, int[]b){
        int [] res = new int[a.length+b.length];
        int indx=0 , p1=0,p2=0;

        while(a.length>p1 && b.length>p2){
            if (indx%2==0) {
                res[indx++] = a[p1++];
            }
            else{
                res[indx++]=b[p2++];
            }
        }

        while(a.length>p1){
            res[indx++]=a[p1++];
        }

         while(b.length>p2){
            res[indx++]=b[p2++];
        }
        return res;
    }
}
